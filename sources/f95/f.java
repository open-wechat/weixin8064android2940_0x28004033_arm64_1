package f95;

import java.io.InputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f227567a;

    /* renamed from: b, reason: collision with root package name */
    public final InputStream f227568b;

    /* renamed from: c, reason: collision with root package name */
    public int f227569c;

    /* renamed from: d, reason: collision with root package name */
    public int f227570d;

    public f(InputStream is5) {
        o.g(is5, "is");
        this.f227568b = is5;
        this.f227569c = is5.read();
        this.f227570d = is5.read();
    }

    public final int a(boolean z16) {
        if (this.f227567a == 8) {
            this.f227569c = this.f227570d;
            this.f227570d = this.f227568b.read();
            this.f227567a = 0;
            if (this.f227569c == -1) {
                return -1;
            }
        }
        int i16 = this.f227569c;
        int i17 = this.f227567a;
        int i18 = (i16 >> (7 - i17)) & 1;
        this.f227567a = i17 + 1;
        return i18;
    }

    public final boolean b(String message) {
        o.g(message, "message");
        return a(true) == 1;
    }

    public final long c(int i16) {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long jA = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            jA = (jA << 1) | a(true);
        }
        return jA;
    }

    public final int d(String message) {
        o.g(message, "message");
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

    public final void e(int i16) {
        if (i16 > 64) {
            throw new IllegalArgumentException("Can not skip more then 64 bit");
        }
        for (int i17 = 0; i17 < i16; i17++) {
            a(true);
        }
    }

    public final void f(int i16) {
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

    public final void g(String message) {
        o.g(message, "message");
        int i16 = 0;
        while (a(true) == 0) {
            i16++;
        }
        if (i16 > 0) {
            e(i16);
        }
    }
}
