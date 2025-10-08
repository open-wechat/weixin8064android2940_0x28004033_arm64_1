package ma3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.formatdetector.FormatDetector;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.nio.ByteBuffer;
import java.util.HashSet;
import v93.i;
import v93.j;
import yt0.e;

/* loaded from: classes8.dex */
public class a implements IDataSource {

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f303701d;

    /* renamed from: e, reason: collision with root package name */
    public long f303702e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f303703f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public final String f303704g;

    public a(ByteBuffer byteBuffer, String str) {
        this.f303701d = byteBuffer;
        this.f303704g = str;
    }

    public boolean a() {
        e eVar = i.s().V;
        return ((HashSet) ((j) eVar).f380415a.f380403o).contains(this.f303704g);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f303703f) {
            this.f303701d = null;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return this.f303701d == null ? AudioFormat.AudioType.UNSUPPORT : FormatDetector.getAudioFormat((IDataSource) this, false);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        synchronized (this.f303703f) {
            synchronized (i.s().U) {
                if (this.f303701d == null || !a()) {
                    return -1L;
                }
                return this.f303701d.limit();
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        synchronized (this.f303703f) {
            synchronized (i.s().U) {
                ByteBuffer byteBuffer = this.f303701d;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                }
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        if (this.f303701d == null) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "buffer is null", null);
            return -1;
        }
        if (getSize() <= 0) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "getSize <= 0", null);
            return -1;
        }
        if (bArr == null || bArr.length <= 0) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "bytes is null", null);
            return -1;
        }
        if (j16 < 0 || i16 < 0 || i17 <= 0) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "position:%d, offset:%d, size:%d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
            return -1;
        }
        if (i16 + i17 > bArr.length) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "offset:%d, size:%d, bytes.length:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(bArr.length));
            return -1;
        }
        if (i17 + j16 > getSize()) {
            m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "position:%d, size:%d, getSize():%d", Long.valueOf(j16), Integer.valueOf(i17), Long.valueOf(getSize()));
        }
        if (this.f303702e == 0) {
            this.f303702e = getSize();
        }
        long j17 = this.f303702e;
        if (j17 > 0 && j16 > j17 && i17 > 0) {
            return -1;
        }
        synchronized (this.f303703f) {
            synchronized (i.s().U) {
                if (this.f303701d == null || !a()) {
                    return -1;
                }
                this.f303701d.position((int) j16);
                if (!this.f303701d.hasRemaining()) {
                    m2.e("MicroMsg.Audio.InputStreamByteBufferDataSource", "no remaining", null);
                    return -1;
                }
                int iMin = Math.min(i17, this.f303701d.remaining());
                if (a()) {
                    this.f303701d.get(bArr, i16, iMin);
                }
                return iMin;
            }
        }
    }
}
