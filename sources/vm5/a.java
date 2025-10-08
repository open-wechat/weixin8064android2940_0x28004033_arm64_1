package vm5;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class a implements Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static final long[] f384681h = new long[64];

    /* renamed from: d, reason: collision with root package name */
    public final g f384682d;

    /* renamed from: e, reason: collision with root package name */
    public final ByteOrder f384683e;

    /* renamed from: f, reason: collision with root package name */
    public long f384684f;

    /* renamed from: g, reason: collision with root package name */
    public int f384685g;

    static {
        for (int i16 = 1; i16 <= 63; i16++) {
            long[] jArr = f384681h;
            jArr[i16] = (jArr[i16 - 1] << 1) + 1;
        }
    }

    public a(InputStream inputStream, ByteOrder byteOrder) {
        this.f384682d = new g(inputStream);
        this.f384683e = byteOrder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(int r13) throws java.io.IOException {
        /*
            r12 = this;
            if (r13 < 0) goto L86
            r0 = 63
            if (r13 > r0) goto L86
        L6:
            int r0 = r12.f384685g
            java.nio.ByteOrder r1 = r12.f384683e
            r2 = 0
            vm5.g r4 = r12.f384682d
            if (r0 >= r13) goto L3b
            r5 = 57
            if (r0 >= r5) goto L3b
            int r0 = r4.read()
            long r5 = (long) r0
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 >= 0) goto L1f
            r0 = 1
            goto L3c
        L1f:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2 = 8
            if (r1 != r0) goto L2f
            long r0 = r12.f384684f
            int r3 = r12.f384685g
            long r3 = r5 << r3
            long r0 = r0 | r3
            r12.f384684f = r0
            goto L35
        L2f:
            long r0 = r12.f384684f
            long r0 = r0 << r2
            long r0 = r0 | r5
            r12.f384684f = r0
        L35:
            int r0 = r12.f384685g
            int r0 = r0 + r2
            r12.f384685g = r0
            goto L6
        L3b:
            r0 = 0
        L3c:
            if (r0 == 0) goto L41
            r0 = -1
            return r0
        L41:
            int r0 = r12.f384685g
            if (r0 >= r13) goto L81
            int r0 = r13 - r0
            int r5 = 8 - r0
            int r4 = r4.read()
            long r6 = (long) r4
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 >= 0) goto L53
            goto L80
        L53:
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            long[] r3 = vm5.a.f384681h
            if (r1 != r2) goto L68
            r1 = r3[r0]
            long r1 = r1 & r6
            long r8 = r12.f384684f
            int r4 = r12.f384685g
            long r1 = r1 << r4
            long r1 = r1 | r8
            r12.f384684f = r1
            long r6 = r6 >>> r0
            r0 = r3[r5]
            goto L76
        L68:
            long r1 = r12.f384684f
            long r1 = r1 << r0
            long r8 = r6 >>> r5
            r10 = r3[r0]
            long r8 = r8 & r10
            long r0 = r1 | r8
            r12.f384684f = r0
            r0 = r3[r5]
        L76:
            long r0 = r0 & r6
            long r6 = r12.f384684f
            r2 = r3[r13]
            long r6 = r6 & r2
            r12.f384684f = r0
            r12.f384685g = r5
        L80:
            return r6
        L81:
            long r0 = r12.b(r13)
            return r0
        L86:
            java.io.IOException r13 = new java.io.IOException
            java.lang.String r0 = "count must not be negative or greater than 63"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: vm5.a.a(int):long");
    }

    public final long b(int i16) {
        long j16;
        ByteOrder byteOrder = this.f384683e;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        long[] jArr = f384681h;
        if (byteOrder == byteOrder2) {
            long j17 = this.f384684f;
            j16 = j17 & jArr[i16];
            this.f384684f = j17 >>> i16;
        } else {
            j16 = (this.f384684f >> (this.f384685g - i16)) & jArr[i16];
        }
        this.f384685g -= i16;
        return j16;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f384682d.close();
    }
}
