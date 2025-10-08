package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f82355d;

    public e0(o0 o0Var) {
        this.f82355d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k kVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j(this.f82355d.f82422a, "onCloseButtonClick", null);
        if (this.f82355d.f82439r) {
            m2.s(this.f82355d.f82422a, "onCloseButtonClick when mPipClickProcessing, return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o0 o0Var = this.f82355d;
        if (o0Var.f82442u) {
            m2.s(o0Var.f82422a, "onCloseButtonClick when mIsTransfering, return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        c cVar = o0Var.f82437p;
        if (cVar != null && (kVar = o0Var.C) != null) {
            ((p0) kVar).b(cVar.f82341i, n.PIP_CLOSE_BUTTON_CLICKED);
        }
        o0.c(this.f82355d);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/pip/AppBrandPipManager$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
