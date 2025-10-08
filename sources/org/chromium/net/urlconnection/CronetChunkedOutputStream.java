package org.chromium.net.urlconnection;

import java.io.IOException;
import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* loaded from: classes11.dex */
final class CronetChunkedOutputStream extends CronetOutputStream {
    private final ByteBuffer mBuffer;
    private final CronetHttpURLConnection mConnection;
    private boolean mLastChunk;
    private final MessageLoop mMessageLoop;
    private final UploadDataProvider mUploadDataProvider = new UploadDataProviderImpl();

    public class UploadDataProviderImpl extends UploadDataProvider {
        public /* synthetic */ UploadDataProviderImpl(CronetChunkedOutputStream cronetChunkedOutputStream, b bVar) {
            this();
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return -1L;
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (byteBuffer.remaining() < CronetChunkedOutputStream.this.mBuffer.remaining()) {
                int iLimit = CronetChunkedOutputStream.this.mBuffer.limit();
                byteBuffer.put(CronetChunkedOutputStream.this.mBuffer);
                uploadDataSink.onReadSucceeded(false);
                return;
            }
            byteBuffer.put(CronetChunkedOutputStream.this.mBuffer);
            uploadDataSink.onReadSucceeded(CronetChunkedOutputStream.this.mLastChunk);
            if (CronetChunkedOutputStream.this.mLastChunk) {
                return;
            }
            CronetChunkedOutputStream.this.mMessageLoop.quit();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            uploadDataSink.onRewindError(new HttpRetryException("Cannot retry streamed Http body", -1));
        }

        private UploadDataProviderImpl() {
        }
    }

    public CronetChunkedOutputStream(CronetHttpURLConnection cronetHttpURLConnection, int i16, MessageLoop messageLoop) {
        cronetHttpURLConnection.getClass();
        if (i16 <= 0) {
            throw new IllegalArgumentException("chunkLength should be greater than 0");
        }
        this.mBuffer = ByteBuffer.allocate(i16);
        this.mConnection = cronetHttpURLConnection;
        this.mMessageLoop = messageLoop;
    }

    private void ensureBufferHasRemaining() throws IOException {
        if (this.mBuffer.hasRemaining()) {
            return;
        }
        uploadBufferInternal();
    }

    private void uploadBufferInternal() throws IOException {
        checkNotClosed();
        this.mMessageLoop.loop();
        checkNoException();
    }

    @Override // org.chromium.net.urlconnection.CronetOutputStream
    public void checkReceivedEnoughContent() {
    }

    @Override // org.chromium.net.urlconnection.CronetOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (this.mLastChunk) {
            return;
        }
        this.mLastChunk = true;
    }

    @Override // org.chromium.net.urlconnection.CronetOutputStream
    public UploadDataProvider getUploadDataProvider() {
        return this.mUploadDataProvider;
    }

    @Override // org.chromium.net.urlconnection.CronetOutputStream
    public void setConnected() {
    }

    @Override // java.io.OutputStream
    public void write(int i16) throws IOException {
        ensureBufferHasRemaining();
        this.mBuffer.put((byte) i16);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        checkNotClosed();
        if (bArr.length - i16 < i17 || i16 < 0 || i17 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i18 = i17;
        while (i18 > 0) {
            int iMin = Math.min(i18, this.mBuffer.remaining());
            this.mBuffer.put(bArr, (i16 + i17) - i18, iMin);
            i18 -= iMin;
            ensureBufferHasRemaining();
        }
    }
}
