package t81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class r0 implements kf.g {

    /* renamed from: a */
    public int f362311a;

    /* renamed from: b */
    public int f362312b;

    /* renamed from: c */
    public int f362313c;

    /* renamed from: d */
    public int f362314d;

    /* renamed from: e */
    public int f362315e;

    /* renamed from: f */
    public int f362316f;

    /* renamed from: g */
    public String f362317g;

    /* renamed from: h */
    public float f362318h;

    /* renamed from: i */
    public float f362319i;

    public boolean a(String str, int i16, int i17, int i18, int i19) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoScaleHandler", "calculateScale, scale type is null", null);
            return false;
        }
        if (i16 == 0 || i17 == 0 || i18 == 0 || i19 == 0) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoScaleHandler", "calculateScale, width or height is 0", null);
            return false;
        }
        if (str.equalsIgnoreCase(this.f362317g) && this.f362311a == i16 && this.f362312b == i17 && this.f362313c == i18 && this.f362314d == i19) {
            m2.s("MicroMsg.SameLayer.AppBrandVideoScaleHandler", "calculateScale, same as last calculated", null);
            return true;
        }
        this.f362317g = str;
        this.f362311a = i16;
        this.f362312b = i17;
        this.f362313c = i18;
        this.f362314d = i19;
        float f16 = (i18 * 1.0f) / i19;
        float f17 = (i16 * 1.0f) / i17;
        if (str.equalsIgnoreCase("contain")) {
            int i26 = this.f362311a;
            int i27 = this.f362312b;
            if (i26 < i27) {
                int i28 = (int) (i26 / f16);
                this.f362316f = i28;
                this.f362315e = i26;
                if (i28 > i27) {
                    this.f362315e = (int) (i27 * f16);
                    this.f362316f = i27;
                }
            } else {
                int i29 = (int) (i27 * f16);
                this.f362315e = i29;
                this.f362316f = i27;
                if (i29 > i26) {
                    this.f362316f = (int) (i26 / f16);
                    this.f362315e = i26;
                }
            }
        } else if (this.f362317g.equalsIgnoreCase("fill")) {
            this.f362316f = this.f362312b;
            this.f362315e = this.f362311a;
        } else if (this.f362317g.equalsIgnoreCase("cover")) {
            int i36 = this.f362311a;
            int i37 = this.f362312b;
            if (i36 > i37) {
                int i38 = (int) (i36 / f16);
                this.f362316f = i38;
                this.f362315e = i36;
                if (i38 < i37) {
                    this.f362315e = (int) (i37 * f16);
                    this.f362316f = i37;
                }
            } else {
                int i39 = (int) (i37 * f16);
                this.f362315e = i39;
                this.f362316f = i37;
                if (i39 < i36) {
                    this.f362316f = (int) (i36 / f16);
                    this.f362315e = i36;
                }
            }
        } else if (Math.abs(f16 - f17) > 0.05d) {
            int i46 = this.f362311a;
            int i47 = this.f362312b;
            if (i46 < i47) {
                this.f362316f = (int) (i46 / f16);
                this.f362315e = i46;
            } else {
                this.f362315e = (int) (i47 * f16);
                this.f362316f = i47;
            }
        } else {
            int i48 = this.f362311a;
            int i49 = this.f362312b;
            if (i48 > i49) {
                this.f362316f = (int) (i48 / f16);
                this.f362315e = i48;
            } else {
                this.f362315e = (int) (i49 * f16);
                this.f362316f = i49;
            }
        }
        this.f362318h = (this.f362315e * 1.0f) / this.f362311a;
        this.f362319i = (this.f362316f * 1.0f) / this.f362312b;
        return true;
    }
}
