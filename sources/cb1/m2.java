package cb1;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Drawable f21627d;

    /* renamed from: e */
    public final /* synthetic */ l2 f21628e;

    public m2(l2 l2Var, Drawable drawable) {
        this.f21628e = l2Var;
        this.f21627d = drawable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Drawable drawable = this.f21627d;
        l2 l2Var = this.f21628e;
        l2Var.f21597d = drawable;
        if (l2Var.a()) {
            Drawable drawable2 = l2Var.f21597d;
            g gVar = (g) l2Var.f21605o;
            gVar.f21542g = drawable2;
            if (gVar.p()) {
                return;
            }
            gVar.f21541f.c(drawable2);
        }
    }
}
