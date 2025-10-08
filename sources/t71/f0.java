package t71;

import c71.m1;

/* loaded from: classes14.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f361962a;

    /* renamed from: b, reason: collision with root package name */
    public m1 f361963b = m1.DEFAULT;

    /* renamed from: c, reason: collision with root package name */
    public int f361964c;

    /* renamed from: d, reason: collision with root package name */
    public int f361965d;

    /* renamed from: e, reason: collision with root package name */
    public int f361966e;

    /* renamed from: f, reason: collision with root package name */
    public int f361967f;

    /* renamed from: g, reason: collision with root package name */
    public int f361968g;

    /* renamed from: h, reason: collision with root package name */
    public int f361969h;

    public final void a(float f16, float f17) {
        if (!this.f361962a) {
            int i16 = this.f361964c;
            int i17 = this.f361965d;
            if (i16 < i17) {
                this.f361969h = (int) (i16 / f16);
                this.f361968g = i16;
                return;
            } else {
                this.f361968g = (int) (i17 * f16);
                this.f361969h = i17;
                return;
            }
        }
        if (Math.abs(f16 - f17) > 0.05d) {
            int i18 = this.f361964c;
            int i19 = this.f361965d;
            if (i18 < i19) {
                this.f361969h = (int) (i18 / f16);
                this.f361968g = i18;
                return;
            } else {
                this.f361968g = (int) (i19 * f16);
                this.f361969h = i19;
                return;
            }
        }
        int i26 = this.f361964c;
        int i27 = this.f361965d;
        if (i26 > i27) {
            this.f361969h = (int) (i26 / f16);
            this.f361968g = i26;
        } else {
            this.f361968g = (int) (i27 * f16);
            this.f361969h = i27;
        }
    }
}
