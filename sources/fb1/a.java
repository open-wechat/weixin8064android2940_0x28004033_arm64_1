package fb1;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class a extends b {

    /* renamed from: c */
    public int f227663c;

    public a(p5 p5Var) {
        super(p5Var);
        this.f227663c = 0;
    }

    @Override // fb1.e
    public void a() {
        Window window;
        this.f227665b.set(d.HIDDEN);
        Activity activityA = mt4.a.a(this.f227664a.getF139119d());
        if (activityA == null || activityA.isFinishing() || activityA.isDestroyed() || (window = activityA.getWindow()) == null) {
            return;
        }
        window.addFlags(1024);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4 | 256);
    }

    @Override // fb1.e
    public void b() {
    }

    @Override // fb1.b, fb1.e
    public void c() {
        super.c();
        int iOrdinal = ((d) this.f227665b.get()).ordinal();
        if (iOrdinal == 0) {
            f(true);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            a();
        }
    }

    @Override // fb1.e
    public void d() {
        f(false);
    }

    public void e(boolean z16, int i16) {
        boolean z17 = i16 != this.f227663c;
        this.f227663c = i16;
        if (2 != i16) {
            if ((z17 || this.f227665b.get() == d.SHOWN) && !z16) {
                f(false);
                return;
            }
            return;
        }
        Activity activityL0 = this.f227664a.L0();
        if ((activityL0 != null && activityL0.isInMultiWindowMode() && activityL0.getRequestedOrientation() == 1) || z16) {
            return;
        }
        a();
    }

    public final void f(boolean z16) {
        Window window;
        this.f227665b.set(d.SHOWN);
        p5 p5Var = this.f227664a;
        if (!(p5Var.getF139119d() instanceof Activity) || (window = ((Activity) p5Var.getF139119d()).getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        window.clearFlags(1024);
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-5));
    }
}
