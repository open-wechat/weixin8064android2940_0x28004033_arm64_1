package com.tencent.liteav.videoconsumer.decoder;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    int f28460b;

    /* renamed from: c, reason: collision with root package name */
    private InputStream f28461c;

    /* renamed from: d, reason: collision with root package name */
    private int f28462d;

    /* renamed from: e, reason: collision with root package name */
    private int f28463e;

    /* renamed from: f, reason: collision with root package name */
    private final OutputStream f28464f;

    /* renamed from: h, reason: collision with root package name */
    private int f28466h;

    /* renamed from: a, reason: collision with root package name */
    protected a f28459a = new a();

    /* renamed from: g, reason: collision with root package name */
    private int[] f28465g = new int[8];

    public b(InputStream inputStream, OutputStream outputStream) {
        this.f28461c = inputStream;
        this.f28464f = outputStream;
        this.f28462d = inputStream.read();
        this.f28463e = inputStream.read();
    }

    private int c(boolean z16) throws IOException {
        if (this.f28460b == 8) {
            f();
            if (this.f28462d == -1) {
                return -1;
            }
        }
        int i16 = this.f28462d;
        int i17 = this.f28460b;
        int i18 = (i16 >> (7 - i17)) & 1;
        this.f28460b = i17 + 1;
        if (z16 && this.f28464f != null) {
            f(i18);
        }
        return i18;
    }

    private long e(int i16) {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long jC = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            jC = (jC << 1) | c(true);
        }
        return jC;
    }

    private void f() {
        this.f28462d = this.f28463e;
        this.f28463e = this.f28461c.read();
        this.f28460b = 0;
    }

    private int g() {
        int i16 = 0;
        while (c(true) == 0) {
            i16++;
        }
        if (i16 <= 0) {
            return 0;
        }
        return (int) (((1 << i16) - 1) + e(i16));
    }

    private void h() throws IOException {
        int[] iArr = this.f28465g;
        this.f28464f.write(iArr[7] | (iArr[0] << 7) | (iArr[1] << 6) | (iArr[2] << 5) | (iArr[3] << 4) | (iArr[4] << 3) | (iArr[5] << 2) | (iArr[6] << 1));
    }

    public final boolean a(boolean z16) {
        return c(z16) == 1;
    }

    public final void b(int i16) throws IOException {
        a(i16);
    }

    public final void d() throws IOException {
        int i16 = 0;
        while (c(true) == 0) {
            i16++;
        }
        if (i16 > 0) {
            a(i16);
        }
    }

    public final long a() {
        long jE = e(8);
        String.valueOf(jE);
        return jE;
    }

    public final int b() {
        int i16 = 0;
        while (c(false) == 0) {
            i16++;
        }
        if (i16 <= 0) {
            return 0;
        }
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long jC = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            jC = (jC << 1) | c(false);
        }
        return (int) (((1 << i16) - 1) + jC);
    }

    public final void d(int i16) throws IOException {
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (i18 >= 15) {
                break;
            }
            int i26 = (1 << i18) + i19;
            if (i16 < i26) {
                i17 = i18;
                break;
            } else {
                i18++;
                i19 = i26;
            }
        }
        a(0L, i17);
        f(1);
        a(i16 - i19, i17);
    }

    public final void e() throws IOException {
        f(1);
        a(0L, 8 - this.f28466h);
        for (int i16 = this.f28466h; i16 < 8; i16++) {
            this.f28465g[i16] = 0;
        }
        this.f28466h = 0;
        h();
    }

    private void f(int i16) throws IOException {
        if (this.f28466h == 8) {
            this.f28466h = 0;
            h();
        }
        int[] iArr = this.f28465g;
        int i17 = this.f28466h;
        this.f28466h = i17 + 1;
        iArr[i17] = i16;
    }

    public final void a(int i16) throws IOException {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not skip more then 64 bit");
        }
        for (int i17 = 0; i17 < i16; i17++) {
            c(true);
        }
    }

    public final void b(boolean z16) throws IOException {
        f(z16 ? 1 : 0);
    }

    private void a(long j16, int i16) throws IOException {
        for (int i17 = 0; i17 < i16; i17++) {
            f(((int) (j16 >> ((i16 - i17) - 1))) & 1);
        }
    }

    public final int c() {
        int iG = g();
        String.valueOf(iG);
        return iG;
    }

    public final void c(int i16) {
        int[] iArr = new int[i16];
        int i17 = 8;
        int i18 = 8;
        for (int i19 = 0; i19 < i16; i19++) {
            if (i17 != 0) {
                int iG = g();
                int i26 = ((iG >> 1) + (iG & 1)) * ((r4 << 1) - 1);
                String.valueOf(i26);
                i17 = ((i26 + i18) + 256) % 256;
            }
            if (i17 != 0) {
                i18 = i17;
            }
            iArr[i19] = i18;
        }
    }
}
