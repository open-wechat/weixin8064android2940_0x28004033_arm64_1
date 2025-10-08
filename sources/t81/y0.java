package t81;

import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;

/* loaded from: classes8.dex */
public class y0 implements p003if.b {

    /* renamed from: a */
    public final /* synthetic */ g1 f362349a;

    public y0(g1 g1Var) {
        this.f362349a = g1Var;
    }

    public void a(int i16, int i17) {
        com.tencent.mm.plugin.appbrand.pip.c cVar;
        AppBrandPipContainerView appBrandPipContainerView;
        f1 f1Var = this.f362349a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            float f16 = (i16 * 100.0f) / i17;
            int i18 = i17 - i16;
            if (f16 >= 99.0f && i18 <= 1000) {
                com.tencent.mm.plugin.appbrand.pip.y yVar = (com.tencent.mm.plugin.appbrand.pip.y) mVar;
                yVar.getClass();
                f1Var.getKey();
                String str = yVar.f82471a.f82422a;
                return;
            }
            com.tencent.mm.plugin.appbrand.pip.y yVar2 = (com.tencent.mm.plugin.appbrand.pip.y) mVar;
            yVar2.getClass();
            String key = f1Var.getKey();
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = yVar2.f82471a;
            String str2 = o0Var.f82434m;
            if (str2 == null || !str2.equals(key) || (cVar = o0Var.f82437p) == null || (appBrandPipContainerView = o0Var.f82427f) == null) {
                return;
            }
            appBrandPipContainerView.post(new com.tencent.mm.plugin.appbrand.pip.v(yVar2, cVar.f82335c, f16));
        }
    }
}
