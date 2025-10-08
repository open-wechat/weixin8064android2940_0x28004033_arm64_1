package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

/* loaded from: classes13.dex */
public class b3 {

    /* renamed from: a */
    public int f7649a;

    /* renamed from: b */
    public int f7650b;

    /* renamed from: d */
    public int f7652d = -1;

    /* renamed from: f */
    public boolean f7654f = false;

    /* renamed from: c */
    public int f7651c = Integer.MIN_VALUE;

    /* renamed from: e */
    public Interpolator f7653e = null;

    public b3(int i16, int i17) {
        this.f7649a = i16;
        this.f7650b = i17;
    }

    public void a(RecyclerView recyclerView) {
        int i16 = this.f7652d;
        if (i16 >= 0) {
            this.f7652d = -1;
            recyclerView.E0(i16);
            this.f7654f = false;
            return;
        }
        if (this.f7654f) {
            Interpolator interpolator = this.f7653e;
            if (interpolator != null && this.f7651c < 1) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int i17 = this.f7651c;
            if (i17 < 1) {
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            if (interpolator != null) {
                recyclerView.f7586v1.c(this.f7649a, this.f7650b, i17, interpolator);
            } else if (i17 == Integer.MIN_VALUE) {
                g3 g3Var = recyclerView.f7586v1;
                int i18 = this.f7649a;
                int i19 = this.f7650b;
                g3Var.c(i18, i19, g3Var.a(i18, i19, 0, 0), RecyclerView.T1);
            } else {
                g3 g3Var2 = recyclerView.f7586v1;
                int i26 = this.f7649a;
                int i27 = this.f7650b;
                g3Var2.getClass();
                g3Var2.c(i26, i27, i17, RecyclerView.T1);
            }
            this.f7654f = false;
        }
    }

    public void b(int i16, int i17, int i18, Interpolator interpolator) {
        this.f7649a = i16;
        this.f7650b = i17;
        this.f7651c = i18;
        this.f7653e = interpolator;
        this.f7654f = true;
    }
}
