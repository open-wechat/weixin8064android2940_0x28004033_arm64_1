package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.h4;
import com.tencent.mm.plugin.appbrand.page.j3;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f82362d;

    public f0(o0 o0Var) {
        this.f82362d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 o0Var;
        u2 u2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j(this.f82362d.f82422a, "onClick, mIsPipVideoRelatedPagePushed: " + this.f82362d.f82436o + ", mPipVideoRelatedPage: " + o0.k(this.f82362d.f82435n), null);
        o0 o0Var2 = this.f82362d;
        if (o0Var2.f82442u) {
            m2.j(o0Var2.f82422a, "onClick when mIsTransfering, return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!o0Var2.f82439r && (u2Var = (o0Var = this.f82362d).f82435n) != null) {
            if (o0Var.f82436o) {
                g3 g3Var = o0Var.f82425d;
                g3Var.getClass();
                g3Var.d0(new j3(g3Var, u2Var, "scene_other"));
            } else {
                String currentUrl = u2Var.getCurrentUrl();
                g3 g3Var2 = this.f82362d.f82425d;
                g3Var2.getClass();
                g3Var2.d0(new h4(g3Var2, currentUrl, null));
            }
            this.f82362d.f82439r = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
