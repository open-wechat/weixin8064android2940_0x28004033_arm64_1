package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rn0.q f163018d;

    /* renamed from: e */
    public final /* synthetic */ Context f163019e;

    public a(rn0.q qVar, Context context) {
        this.f163018d = qVar;
        this.f163019e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/AppBrandAuthorizationFiller$onFill$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rn0.q qVar = this.f163018d;
        if (qVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AppBrandAuthorizationFiller$onFill$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = qVar.f347430g2;
        w0Var.f275967k = 1212;
        w0Var.f275956d = qVar.f347498x2;
        ((oc) b5Var).Ia(this.f163019e, w0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AppBrandAuthorizationFiller$onFill$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
