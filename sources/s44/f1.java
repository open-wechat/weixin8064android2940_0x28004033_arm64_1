package s44;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.text.SimpleDateFormat;

/* loaded from: classes10.dex */
public class f1 implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public int f351823d = 12480;

    /* renamed from: e, reason: collision with root package name */
    public boolean f351824e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f351825f = false;

    /* renamed from: g, reason: collision with root package name */
    public int f351826g = 3;

    /* renamed from: h, reason: collision with root package name */
    public boolean f351827h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f351828i = false;

    public static f1 a(int i16, boolean z16, boolean z17) {
        f1 f1Var = new f1();
        f1Var.r(true);
        f1Var.o(true);
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        f1Var.s(true);
        f1Var.f351823d |= TPMediaCodecProfileLevel.HEVCMainTierLevel62;
        f1Var.l(false);
        f1Var.p(z17);
        f1Var.j(true);
        f1Var.h(false);
        f1Var.f(false);
        if (z16) {
            f1Var.f351823d |= TPMediaCodecProfileLevel.HEVCHighTierLevel62;
        } else {
            f1Var.f351823d &= -33554433;
        }
        f1Var.f351823d |= 67108864;
        f1Var.g(true);
        f1Var.f351826g = i16;
        return f1Var;
    }

    public f1 b(boolean z16) {
        if (z16) {
            this.f351823d |= 256;
        } else {
            this.f351823d &= -257;
        }
        return this;
    }

    public f1 c(boolean z16) {
        if (z16) {
            this.f351823d |= 64;
        } else {
            this.f351823d &= -65;
        }
        return this;
    }

    public Object clone() {
        try {
            return (f1) super.clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    public f1 d(boolean z16) {
        if (z16) {
            this.f351823d |= 1;
        } else {
            this.f351823d &= -2;
        }
        return this;
    }

    public f1 e(boolean z16) {
        if (z16) {
            this.f351823d |= 2;
        } else {
            this.f351823d &= -3;
        }
        return this;
    }

    public f1 f(boolean z16) {
        if (z16) {
            this.f351823d |= 8192;
        } else {
            this.f351823d &= -8193;
        }
        return this;
    }

    public f1 g(boolean z16) {
        if (z16) {
            this.f351823d |= 16384;
        } else {
            this.f351823d &= -16385;
        }
        return this;
    }

    public f1 h(boolean z16) {
        if (z16) {
            this.f351823d |= 128;
        } else {
            this.f351823d &= -129;
        }
        return this;
    }

    public f1 i(boolean z16) {
        if (z16) {
            this.f351823d |= 4;
        } else {
            this.f351823d &= -5;
        }
        return this;
    }

    public f1 j(boolean z16) {
        if (z16) {
            this.f351823d |= 1048576;
        } else {
            this.f351823d &= -1048577;
        }
        return this;
    }

    public boolean k(int i16) {
        return (i16 & this.f351823d) != 0;
    }

    public f1 l(boolean z16) {
        if (z16) {
            this.f351823d |= 512;
        } else {
            this.f351823d &= -513;
        }
        return this;
    }

    public f1 m(boolean z16) {
        if (z16) {
            this.f351823d |= 262144;
        } else {
            this.f351823d &= -262145;
        }
        return this;
    }

    public f1 o(boolean z16) {
        if (z16) {
            this.f351823d |= 32768;
        } else {
            this.f351823d &= -32769;
        }
        return this;
    }

    public f1 p(boolean z16) {
        if (z16) {
            this.f351823d |= 65536;
        } else {
            this.f351823d &= -65537;
        }
        return this;
    }

    public f1 r(boolean z16) {
        if (z16) {
            this.f351823d |= 8;
        } else {
            this.f351823d &= -9;
        }
        return this;
    }

    public f1 s(boolean z16) {
        if (z16) {
            this.f351823d |= 16;
        } else {
            this.f351823d &= -17;
        }
        return this;
    }
}
