package com.tencent.mm.plugin.voip.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes15.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public int f166446a;

    /* renamed from: b, reason: collision with root package name */
    public final InputStream f166447b;

    /* renamed from: c, reason: collision with root package name */
    public int f166448c;

    /* renamed from: d, reason: collision with root package name */
    public int f166449d;

    /* renamed from: e, reason: collision with root package name */
    public final OutputStream f166450e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f166451f;

    /* renamed from: g, reason: collision with root package name */
    public int f166452g;

    public g0(InputStream inputStream) {
        this.f166451f = new int[8];
        this.f166447b = inputStream;
        this.f166450e = null;
        this.f166448c = inputStream.read();
        this.f166449d = inputStream.read();
    }

    public int a(boolean z16) throws IOException {
        if (this.f166446a == 8) {
            this.f166448c = this.f166449d;
            this.f166449d = this.f166447b.read();
            this.f166446a = 0;
            if (this.f166448c == -1) {
                return -1;
            }
        }
        int i16 = this.f166448c;
        int i17 = this.f166446a;
        int i18 = (i16 >> (7 - i17)) & 1;
        this.f166446a = i17 + 1;
        if (z16 && this.f166450e != null) {
            i(i18);
        }
        return i18;
    }

    public boolean b(boolean z16) {
        return a(z16) == 1;
    }

    public long c(int i16) {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long jA = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            jA = (jA << 1) | a(true);
        }
        return jA;
    }

    public long d(int i16, String str) {
        long jC = c(i16);
        String.valueOf(jC);
        return jC;
    }

    public int e(String str) {
        int iC = 0;
        int i16 = 0;
        while (a(true) == 0) {
            i16++;
        }
        if (i16 > 0) {
            iC = (int) (((1 << i16) - 1) + c(i16));
        }
        String.valueOf(iC);
        return iC;
    }

    public void f(int i16) throws IOException {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not skip more then 64 bit");
        }
        for (int i17 = 0; i17 < i16; i17++) {
            a(true);
        }
    }

    public void g(int i16) {
        int[] iArr = new int[i16];
        int i17 = 8;
        int i18 = 8;
        for (int i19 = 0; i19 < i16; i19++) {
            if (i17 != 0) {
                int i26 = 0;
                while (a(true) == 0) {
                    i26++;
                }
                int iC = i26 > 0 ? (int) (((1 << i26) - 1) + c(i26)) : 0;
                int i27 = ((iC >> 1) + (iC & 1)) * ((r6 << 1) - 1);
                String.valueOf(i27);
                i17 = ((i27 + i18) + 256) % 256;
            }
            if (i17 != 0) {
                i18 = i17;
            }
            iArr[i19] = i18;
        }
    }

    public void h(String str) throws IOException {
        int i16 = 0;
        while (a(true) == 0) {
            i16++;
        }
        if (i16 > 0) {
            f(i16);
        }
    }

    public void i(int i16) throws IOException {
        if (this.f166452g == 8) {
            this.f166452g = 0;
            j();
        }
        int i17 = this.f166452g;
        this.f166452g = i17 + 1;
        this.f166451f[i17] = i16;
    }

    public final void j() throws IOException {
        int[] iArr = this.f166451f;
        this.f166450e.write((iArr[0] << 7) | (iArr[1] << 6) | (iArr[2] << 5) | (iArr[3] << 4) | (iArr[4] << 3) | (iArr[5] << 2) | (iArr[6] << 1) | iArr[7]);
    }

    public void k(long j16, int i16) throws IOException {
        for (int i17 = 0; i17 < i16; i17++) {
            i(((int) (j16 >> ((i16 - i17) - 1))) & 1);
        }
    }

    public void l(int i16, String str) throws IOException {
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
        k(0L, i17);
        i(1);
        k(i16 - i19, i17);
    }

    public g0(InputStream inputStream, OutputStream outputStream) {
        this.f166451f = new int[8];
        this.f166447b = inputStream;
        this.f166450e = outputStream;
        this.f166448c = inputStream.read();
        this.f166449d = inputStream.read();
    }
}
