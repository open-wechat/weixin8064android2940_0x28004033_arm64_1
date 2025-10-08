package bm5;

import com.tencent.wcdb.core.Database;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes14.dex */
public final class s implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public byte f17075d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f17076e;

    /* renamed from: f, reason: collision with root package name */
    public final Inflater f17077f;

    /* renamed from: g, reason: collision with root package name */
    public final t f17078g;

    /* renamed from: h, reason: collision with root package name */
    public final CRC32 f17079h;

    public s(h0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        b0 b0Var = new b0(source);
        this.f17076e = b0Var;
        Inflater inflater = new Inflater(true);
        this.f17077f = inflater;
        this.f17078g = new t(b0Var, inflater);
        this.f17079h = new CRC32();
    }

    public final void a(String str, int i16, int i17) throws IOException {
        if (i17 == i16) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i17), Integer.valueOf(i16)}, 3));
        kotlin.jvm.internal.o.f(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    public final void b(k kVar, long j16, long j17) {
        c0 c0Var = kVar.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        while (true) {
            int i16 = c0Var.f17031c;
            int i17 = c0Var.f17030b;
            if (j16 < i16 - i17) {
                break;
            }
            j16 -= i16 - i17;
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
        }
        while (j17 > 0) {
            int iMin = (int) Math.min(c0Var.f17031c - r6, j17);
            this.f17079h.update(c0Var.f17029a, (int) (c0Var.f17030b + j16), iMin);
            j17 -= iMin;
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
            j16 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17078g.close();
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) throws DataFormatException, IOException {
        CRC32 crc32;
        b0 b0Var;
        k kVar;
        long j17;
        kotlin.jvm.internal.o.g(sink, "sink");
        byte b16 = 1;
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
        }
        if (j16 == 0) {
            return 0L;
        }
        byte b17 = this.f17075d;
        CRC32 crc322 = this.f17079h;
        b0 b0Var2 = this.f17076e;
        if (b17 == 0) {
            b0Var2.d1(10L);
            k kVar2 = b0Var2.f17026d;
            byte bC = kVar2.c(3L);
            boolean z16 = ((bC >> 1) & 1) == 1;
            if (z16) {
                b(b0Var2.f17026d, 0L, 10L);
            }
            a("ID1ID2", 8075, b0Var2.readShort());
            b0Var2.skip(8L);
            if (((bC >> 2) & 1) == 1) {
                b0Var2.d1(2L);
                if (z16) {
                    b(b0Var2.f17026d, 0L, 2L);
                }
                int i16 = kVar2.readShort() & 65535;
                long j18 = (short) (((i16 & 255) << 8) | ((i16 & 65280) >>> 8));
                b0Var2.d1(j18);
                if (z16) {
                    b(b0Var2.f17026d, 0L, j18);
                    j17 = j18;
                } else {
                    j17 = j18;
                }
                b0Var2.skip(j17);
            }
            if (((bC >> 3) & 1) == 1) {
                long jA = b0Var2.a((byte) 0, 0L, Database.DictDefaultMatchValue);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z16) {
                    b(b0Var2.f17026d, 0L, jA + 1);
                }
                b0Var2.skip(jA + 1);
            }
            if (((bC >> 4) & 1) == 1) {
                kVar = kVar2;
                crc32 = crc322;
                long jA2 = b0Var2.a((byte) 0, 0L, Database.DictDefaultMatchValue);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z16) {
                    b0Var = b0Var2;
                    b16 = 1;
                    b(b0Var2.f17026d, 0L, jA2 + 1);
                } else {
                    b0Var = b0Var2;
                    b16 = 1;
                }
                b0Var.skip(jA2 + 1);
            } else {
                kVar = kVar2;
                crc32 = crc322;
                b0Var = b0Var2;
            }
            if (z16) {
                b0Var.d1(2L);
                int i17 = kVar.readShort() & 65535;
                a("FHCRC", (short) (((i17 & 255) << 8) | ((i17 & 65280) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            this.f17075d = b16;
        } else {
            crc32 = crc322;
            b0Var = b0Var2;
        }
        if (this.f17075d == b16) {
            long j19 = sink.f17066e;
            long jF0 = this.f17078g.f0(sink, j16);
            if (jF0 != -1) {
                b(sink, j19, jF0);
                return jF0;
            }
            this.f17075d = (byte) 2;
        }
        if (this.f17075d == 2) {
            a("CRC", b0Var.b(), (int) crc32.getValue());
            a("ISIZE", b0Var.b(), (int) this.f17077f.getBytesWritten());
            this.f17075d = (byte) 3;
            if (!b0Var.u1()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17076e.h();
    }
}
