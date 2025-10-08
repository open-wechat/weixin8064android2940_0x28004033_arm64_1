package rd1;

import android.view.ViewTreeObserver;
import cb1.i2;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;

/* loaded from: classes8.dex */
public final class y implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandTranslateLayout f344450d;

    public y(AppBrandTranslateLayout appBrandTranslateLayout) {
        this.f344450d = appBrandTranslateLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        AppBrandTranslateLayout appBrandTranslateLayout = this.f344450d;
        if (appBrandTranslateLayout.f85790i) {
            appBrandTranslateLayout.f85790i = false;
            b0 b0Var = appBrandTranslateLayout.f85793o;
            if (b0Var != null) {
                kc1.r rVar = (kc1.r) b0Var;
                cb1.v vVar = rVar.f288355a;
                if (vVar != null) {
                    vVar.l();
                }
                new i2().x(rVar.f288356b.getRuntime().g0());
            }
        }
    }
}
