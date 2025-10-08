package ld;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.ma;
import fb1.e;

/* loaded from: classes8.dex */
public final class a implements e {

    /* renamed from: a */
    public final p5 f297480a;

    /* renamed from: b */
    public fb1.d f297481b = null;

    public a(p5 p5Var) {
        this.f297480a = p5Var;
    }

    @Override // fb1.e
    public void a() {
        this.f297481b = fb1.d.HIDDEN;
        e(true);
    }

    @Override // fb1.e
    public void b() {
    }

    @Override // fb1.e
    public void c() {
        if (this.f297481b == null) {
            this.f297481b = this.f297480a.getRuntime().P().f258356r.f258128b ? fb1.d.SHOWN : fb1.d.HIDDEN;
        }
        int iOrdinal = this.f297481b.ordinal();
        if (iOrdinal == 0) {
            d();
        } else {
            if (iOrdinal != 1) {
                return;
            }
            a();
        }
    }

    @Override // fb1.e
    public void d() {
        Window window;
        this.f297481b = fb1.d.SHOWN;
        e(false);
        p5 p5Var = this.f297480a;
        if (!(p5Var.getF139119d() instanceof Activity) || (window = ((Activity) p5Var.getF139119d()).getWindow()) == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public final void e(boolean z16) {
        Activity activityA = mt4.a.a(this.f297480a.getF139119d());
        if (activityA == null) {
            return;
        }
        Window window = activityA.getWindow();
        if (z16) {
            ma.h(window, true, true);
        } else {
            ma.h(window, false, false);
        }
    }

    @Override // fb1.e
    public fb1.d getCurrentState() {
        return this.f297481b;
    }
}
