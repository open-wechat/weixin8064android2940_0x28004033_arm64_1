package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes4.dex */
public class j8 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f181283a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.k1 f181284b = com.tencent.mm.pluginsdk.ui.k1.DEFAULT;

    /* renamed from: c, reason: collision with root package name */
    public int f181285c;

    /* renamed from: d, reason: collision with root package name */
    public int f181286d;

    /* renamed from: e, reason: collision with root package name */
    public int f181287e;

    /* renamed from: f, reason: collision with root package name */
    public int f181288f;

    /* renamed from: g, reason: collision with root package name */
    public int f181289g;

    /* renamed from: h, reason: collision with root package name */
    public int f181290h;

    public boolean a(int i16, int i17, int i18, int i19) {
        if (this.f181285c == i16 && this.f181286d == i17 && this.f181287e == i18 && this.f181288f == i19) {
            return true;
        }
        this.f181285c = i16;
        this.f181286d = i17;
        this.f181287e = i18;
        this.f181288f = i19;
        float f16 = (i18 * 1.0f) / i19;
        float f17 = (i16 * 1.0f) / i17;
        com.tencent.mm.pluginsdk.ui.k1 k1Var = this.f181284b;
        if (k1Var == com.tencent.mm.pluginsdk.ui.k1.DEFAULT) {
            b(f16, f17);
            return false;
        }
        if (k1Var == com.tencent.mm.pluginsdk.ui.k1.CONTAIN) {
            if (i16 < i17) {
                int i26 = (int) (i16 / f16);
                this.f181290h = i26;
                this.f181289g = i16;
                if (i26 <= i17) {
                    return false;
                }
                this.f181289g = (int) (i17 * f16);
                this.f181290h = i17;
                return false;
            }
            int i27 = (int) (i17 * f16);
            this.f181289g = i27;
            this.f181290h = i17;
            if (i27 <= i16) {
                return false;
            }
            this.f181290h = (int) (i16 / f16);
            this.f181289g = i16;
            return false;
        }
        if (k1Var == com.tencent.mm.pluginsdk.ui.k1.FILL) {
            this.f181290h = i17;
            this.f181289g = i16;
            return false;
        }
        if (k1Var != com.tencent.mm.pluginsdk.ui.k1.COVER) {
            b(f16, f17);
            return false;
        }
        if (i16 > i17) {
            int i28 = (int) (i16 / f16);
            this.f181290h = i28;
            this.f181289g = i16;
            if (i28 >= i17) {
                return false;
            }
            this.f181289g = (int) (i17 * f16);
            this.f181290h = i17;
            return false;
        }
        int i29 = (int) (i17 * f16);
        this.f181289g = i29;
        this.f181290h = i17;
        if (i29 >= i16) {
            return false;
        }
        this.f181290h = (int) (i16 / f16);
        this.f181289g = i16;
        return false;
    }

    public final void b(float f16, float f17) {
        if (!this.f181283a) {
            int i16 = this.f181285c;
            int i17 = this.f181286d;
            if (i16 < i17) {
                this.f181290h = (int) (i16 / f16);
                this.f181289g = i16;
                return;
            } else {
                this.f181289g = (int) (i17 * f16);
                this.f181290h = i17;
                return;
            }
        }
        if (Math.abs(f16 - f17) > 0.05d) {
            int i18 = this.f181285c;
            int i19 = this.f181286d;
            if (i18 < i19) {
                this.f181290h = (int) (i18 / f16);
                this.f181289g = i18;
                return;
            } else {
                this.f181289g = (int) (i19 * f16);
                this.f181290h = i19;
                return;
            }
        }
        int i26 = this.f181285c;
        int i27 = this.f181286d;
        if (i26 > i27) {
            this.f181290h = (int) (i26 / f16);
            this.f181289g = i26;
        } else {
            this.f181289g = (int) (i27 * f16);
            this.f181290h = i27;
        }
    }

    public void c() {
        this.f181286d = 0;
        this.f181285c = 0;
        this.f181288f = 0;
        this.f181287e = 0;
        this.f181290h = 0;
        this.f181289g = 0;
    }

    public boolean d(com.tencent.mm.pluginsdk.ui.k1 k1Var) {
        com.tencent.mm.pluginsdk.ui.k1 k1Var2 = this.f181284b;
        boolean z16 = k1Var2 == k1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewSizeCache", "set scale type old[%s] new[%s]", k1Var2, k1Var);
        this.f181284b = k1Var;
        c();
        return !z16;
    }
}
