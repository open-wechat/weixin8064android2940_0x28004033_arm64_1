package g71;

import java.io.IOException;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* loaded from: classes8.dex */
public class h extends Reader {

    /* renamed from: d, reason: collision with root package name */
    public g f236477d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f236478e;

    /* renamed from: f, reason: collision with root package name */
    public CharsetDecoder f236479f;

    /* renamed from: g, reason: collision with root package name */
    public final ByteBuffer f236480g;

    public h(g gVar, String str) throws UnsupportedEncodingException {
        super(gVar);
        this.f236478e = false;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
        this.f236480g = byteBufferAllocate;
        str.getClass();
        this.f236477d = gVar;
        try {
            this.f236479f = Charset.forName(str).newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
            byteBufferAllocate.limit(0);
        } catch (IllegalArgumentException e16) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e16));
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (((Reader) this).lock) {
            CharsetDecoder charsetDecoder = this.f236479f;
            if (charsetDecoder != null) {
                charsetDecoder.reset();
            }
            this.f236479f = null;
            g gVar = this.f236477d;
            if (gVar != null) {
                gVar.close();
                this.f236477d = null;
            }
        }
    }

    @Override // java.io.Reader
    public int read() {
        char c16;
        synchronized (((Reader) this).lock) {
            if (!(this.f236477d != null)) {
                throw new IOException("DataSourceReader is closed");
            }
            char[] cArr = new char[1];
            c16 = read(cArr, 0, 1) != -1 ? cArr[0] : '\uffff';
        }
        return c16;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097 A[Catch: all -> 0x0122, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000e, B:12:0x0015, B:15:0x001b, B:17:0x001d, B:21:0x002f, B:25:0x0038, B:27:0x0044, B:39:0x0089, B:41:0x0097, B:43:0x00a5, B:30:0x004c, B:33:0x0051, B:35:0x0079, B:38:0x007f, B:45:0x00bb, B:47:0x00bf, B:49:0x00c3, B:50:0x00d5, B:52:0x00db, B:55:0x00e4, B:59:0x00f2, B:58:0x00ec, B:54:0x00e1, B:61:0x00f4, B:62:0x0117, B:63:0x0118, B:64:0x011f), top: B:70:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1 A[Catch: all -> 0x0122, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000e, B:12:0x0015, B:15:0x001b, B:17:0x001d, B:21:0x002f, B:25:0x0038, B:27:0x0044, B:39:0x0089, B:41:0x0097, B:43:0x00a5, B:30:0x004c, B:33:0x0051, B:35:0x0079, B:38:0x007f, B:45:0x00bb, B:47:0x00bf, B:49:0x00c3, B:50:0x00d5, B:52:0x00db, B:55:0x00e4, B:59:0x00f2, B:58:0x00ec, B:54:0x00e1, B:61:0x00f4, B:62:0x0117, B:63:0x0118, B:64:0x011f), top: B:70:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec A[Catch: all -> 0x0122, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000e, B:12:0x0015, B:15:0x001b, B:17:0x001d, B:21:0x002f, B:25:0x0038, B:27:0x0044, B:39:0x0089, B:41:0x0097, B:43:0x00a5, B:30:0x004c, B:33:0x0051, B:35:0x0079, B:38:0x007f, B:45:0x00bb, B:47:0x00bf, B:49:0x00c3, B:50:0x00d5, B:52:0x00db, B:55:0x00e4, B:59:0x00f2, B:58:0x00ec, B:54:0x00e1, B:61:0x00f4, B:62:0x0117, B:63:0x0118, B:64:0x011f), top: B:70:0x0003 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a3 -> B:44:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00a5 -> B:44:0x00b8). Please report as a decompilation issue!!! */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(char[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g71.h.read(char[], int, int):int");
    }
}
