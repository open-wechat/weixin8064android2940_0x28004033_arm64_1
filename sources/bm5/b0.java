package bm5;

import com.tencent.wcdb.core.Database;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class b0 implements m {

    /* renamed from: d */
    public final k f17026d;

    /* renamed from: e */
    public boolean f17027e;

    /* renamed from: f */
    public final h0 f17028f;

    public b0(h0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f17028f = source;
        this.f17026d = new k();
    }

    @Override // bm5.m
    public o G(long j16) throws EOFException {
        d1(j16);
        return this.f17026d.G(j16);
    }

    @Override // bm5.m
    public String G0(long j16) throws EOFException {
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j16).toString());
        }
        long j17 = j16 == Database.DictDefaultMatchValue ? Long.MAX_VALUE : j16 + 1;
        byte b16 = (byte) 10;
        long jA = a(b16, 0L, j17);
        k kVar = this.f17026d;
        if (jA != -1) {
            return cm5.a.a(kVar, jA);
        }
        if (j17 < Database.DictDefaultMatchValue && d(j17) && kVar.c(j17 - 1) == ((byte) 13) && d(1 + j17) && kVar.c(j17) == b16) {
            return cm5.a.a(kVar, j17);
        }
        k kVar2 = new k();
        k kVar3 = this.f17026d;
        kVar3.b(kVar2, 0L, Math.min(32, kVar3.f17066e));
        throw new EOFException("\\n not found: limit=" + Math.min(kVar.f17066e, j16) + " content=" + kVar2.t().m() + "\u2026");
    }

    @Override // bm5.m
    public String V0() {
        return G0(Database.DictDefaultMatchValue);
    }

    public long a(byte b16, long j16, long j17) {
        if (!(!this.f17027e)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j16 && j17 >= j16)) {
            throw new IllegalArgumentException(("fromIndex=" + j16 + " toIndex=" + j17).toString());
        }
        while (j16 < j17) {
            long jF = this.f17026d.f(b16, j16, j17);
            if (jF != -1) {
                return jF;
            }
            k kVar = this.f17026d;
            long j18 = kVar.f17066e;
            if (j18 >= j17) {
                return -1L;
            }
            if (this.f17028f.f0(kVar, 8192) == -1) {
                return -1L;
            }
            j16 = Math.max(j16, j18);
        }
        return -1L;
    }

    public int b() throws EOFException {
        d1(4L);
        int i16 = this.f17026d.readInt();
        return ((i16 & 255) << 24) | (((-16777216) & i16) >>> 24) | ((16711680 & i16) >>> 8) | ((65280 & i16) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.f17027e) {
            return;
        }
        this.f17027e = true;
        this.f17028f.close();
        k kVar = this.f17026d;
        kVar.skip(kVar.f17066e);
    }

    @Override // bm5.m
    public boolean d(long j16) {
        k kVar;
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
        }
        if (!(!this.f17027e)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            kVar = this.f17026d;
            if (kVar.f17066e >= j16) {
                return true;
            }
        } while (this.f17028f.f0(kVar, 8192) != -1);
        return false;
    }

    @Override // bm5.m
    public void d1(long j16) throws EOFException {
        if (!d(j16)) {
            throw new EOFException();
        }
    }

    @Override // bm5.m
    public long e1(f0 sink) {
        k kVar;
        kotlin.jvm.internal.o.g(sink, "sink");
        long j16 = 0;
        while (true) {
            h0 h0Var = this.f17028f;
            kVar = this.f17026d;
            if (h0Var.f0(kVar, 8192) == -1) {
                break;
            }
            long jA = kVar.a();
            if (jA > 0) {
                j16 += jA;
                sink.C1(kVar, jA);
            }
        }
        long j17 = kVar.f17066e;
        if (j17 <= 0) {
            return j16;
        }
        long j18 = j16 + j17;
        sink.C1(kVar, j17);
        return j18;
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) {
        kotlin.jvm.internal.o.g(sink, "sink");
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
        }
        if (!(!this.f17027e)) {
            throw new IllegalStateException("closed".toString());
        }
        k kVar = this.f17026d;
        if (kVar.f17066e == 0) {
            if (this.f17028f.f0(kVar, 8192) == -1) {
                return -1L;
            }
        }
        return kVar.f0(sink, Math.min(j16, kVar.f17066e));
    }

    @Override // bm5.m
    public k getBuffer() {
        return this.f17026d;
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17028f.h();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f17027e;
    }

    @Override // bm5.m
    public k l() {
        return this.f17026d;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.o.g(sink, "sink");
        k kVar = this.f17026d;
        if (kVar.f17066e == 0) {
            if (this.f17028f.f0(kVar, 8192) == -1) {
                return -1;
            }
        }
        return kVar.read(sink);
    }

    @Override // bm5.m
    public byte readByte() throws EOFException {
        d1(1L);
        return this.f17026d.readByte();
    }

    @Override // bm5.m
    public void readFully(byte[] sink) throws EOFException {
        k kVar = this.f17026d;
        kotlin.jvm.internal.o.g(sink, "sink");
        try {
            d1(sink.length);
            kVar.readFully(sink);
        } catch (EOFException e16) {
            int i16 = 0;
            while (true) {
                long j16 = kVar.f17066e;
                if (j16 <= 0) {
                    throw e16;
                }
                int i17 = kVar.i(sink, i16, (int) j16);
                if (i17 == -1) {
                    throw new AssertionError();
                }
                i16 += i17;
            }
        }
    }

    @Override // bm5.m
    public int readInt() throws EOFException {
        d1(4L);
        return this.f17026d.readInt();
    }

    @Override // bm5.m
    public long readLong() throws EOFException {
        d1(8L);
        return this.f17026d.readLong();
    }

    @Override // bm5.m
    public short readShort() throws EOFException {
        d1(2L);
        return this.f17026d.readShort();
    }

    @Override // bm5.m
    public void skip(long j16) throws EOFException {
        if (!(!this.f17027e)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j16 > 0) {
            k kVar = this.f17026d;
            if (kVar.f17066e == 0) {
                if (this.f17028f.f0(kVar, 8192) == -1) {
                    throw new EOFException();
                }
            }
            long jMin = Math.min(j16, kVar.f17066e);
            kVar.skip(jMin);
            j16 -= jMin;
        }
    }

    @Override // bm5.m
    public long t0() throws EOFException {
        k kVar;
        byte bC;
        d1(1L);
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            boolean zD = d(i17);
            kVar = this.f17026d;
            if (!zD) {
                break;
            }
            bC = kVar.c(i16);
            if ((bC < ((byte) 48) || bC > ((byte) 57)) && ((bC < ((byte) 97) || bC > ((byte) 102)) && (bC < ((byte) 65) || bC > ((byte) 70)))) {
                break;
            }
            i16 = i17;
        }
        if (i16 == 0) {
            wk5.a.a(16);
            wk5.a.a(16);
            String string = Integer.toString(bC, 16);
            kotlin.jvm.internal.o.f(string, "java.lang.Integer.toStri\u2026(this, checkRadix(radix))");
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return kVar.t0();
    }

    public String toString() {
        return "buffer(" + this.f17028f + ')';
    }

    @Override // bm5.m
    public boolean u1() {
        if (!(!this.f17027e)) {
            throw new IllegalStateException("closed".toString());
        }
        k kVar = this.f17026d;
        if (kVar.u1()) {
            if (this.f17028f.f0(kVar, 8192) == -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x002c, code lost:
    
        if (r4 == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002f, code lost:
    
        wk5.a.a(16);
        wk5.a.a(16);
        r1 = java.lang.Integer.toString(r8, 16);
        kotlin.jvm.internal.o.f(r1, "java.lang.Integer.toStri\u2026(this, checkRadix(radix))");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x004b, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9] or '-' character but was 0x".concat(r1));
     */
    @Override // bm5.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long v1() throws java.io.EOFException {
        /*
            r11 = this;
            r0 = 1
            r11.d1(r0)
            r2 = 0
            r4 = r2
        L8:
            long r6 = r4 + r0
            boolean r8 = r11.d(r6)
            bm5.k r9 = r11.f17026d
            if (r8 == 0) goto L4c
            byte r8 = r9.c(r4)
            r10 = 48
            byte r10 = (byte) r10
            if (r8 < r10) goto L20
            r10 = 57
            byte r10 = (byte) r10
            if (r8 <= r10) goto L2a
        L20:
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L2c
            r5 = 45
            byte r5 = (byte) r5
            if (r8 == r5) goto L2a
            goto L2c
        L2a:
            r4 = r6
            goto L8
        L2c:
            if (r4 == 0) goto L2f
            goto L4c
        L2f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r1 = 16
            wk5.a.a(r1)
            wk5.a.a(r1)
            java.lang.String r1 = java.lang.Integer.toString(r8, r1)
            java.lang.String r2 = "java.lang.Integer.toStri\u2026(this, checkRadix(radix))"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L4c:
            long r0 = r9.v1()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.b0.v1():long");
    }

    @Override // bm5.m
    public void y1(k sink, long j16) throws EOFException {
        k kVar = this.f17026d;
        kotlin.jvm.internal.o.g(sink, "sink");
        try {
            d1(j16);
            kVar.y1(sink, j16);
        } catch (EOFException e16) {
            sink.D(kVar);
            throw e16;
        }
    }
}
