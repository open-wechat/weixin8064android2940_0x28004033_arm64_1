package ib1;

import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f269084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f269085e;

    public c(AppBrandRuntime appBrandRuntime, String str) {
        this.f269084d = appBrandRuntime;
        this.f269085e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 currentPage;
        p5 currentPageView;
        g3 g3VarD0 = this.f269084d.d0();
        if (g3VarD0 == null || (currentPage = g3VarD0.getCurrentPage()) == null || (currentPageView = currentPage.getCurrentPageView()) == null) {
            return;
        }
        le1.i iVar = currentPageView.V;
        p5 p5Var = iVar.f297958a;
        if (p5Var.isRunning()) {
            le1.f fVarC = iVar.c();
            rd1.b bVar = iVar.f297958a.H;
            if (bVar != null) {
                iVar.d(bVar.getTop() + bVar.getMeasuredHeight());
            }
            if (iVar.f297960c == null) {
                le1.d dVar = new le1.d(p5Var.getF139119d());
                iVar.f297960c = dVar;
                fVarC.addView(dVar, new FrameLayout.LayoutParams(-2, -2, 17));
            }
            le1.d dVar2 = (le1.d) iVar.f297960c;
            dVar2.f297947d.setText(this.f269085e);
            q3 q3Var = dVar2.f297949f;
            Runnable runnable = dVar2.f297948e;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, le1.n.L0);
            if (dVar2.getAlpha() == 1.0f || dVar2.f297950g != null) {
                return;
            }
            dVar2.setVisibility(0);
            dVar2.animate().cancel();
            ViewPropertyAnimator viewPropertyAnimatorAnimate = dVar2.animate();
            dVar2.f297950g = viewPropertyAnimatorAnimate;
            viewPropertyAnimatorAnimate.alpha(1.0f).setListener(new le1.b(dVar2)).start();
            dVar2.setVisibility(0);
        }
    }
}
