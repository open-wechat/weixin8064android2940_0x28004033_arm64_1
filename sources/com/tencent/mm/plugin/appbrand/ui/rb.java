package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import com.tencent.mm.autogen.events.RetransmitMsgEvent;
import dl.as;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class rb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoPreviewUI f84764d;

    public rb(AppBrandVideoPreviewUI appBrandVideoPreviewUI) {
        this.f84764d = appBrandVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandVideoPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandVideoPreviewUI appBrandVideoPreviewUI = this.f84764d;
        com.tencent.mm.sdk.platformtools.m2.j(appBrandVideoPreviewUI.f84240e, "hy: on click menu", null);
        RetransmitMsgEvent retransmitMsgEvent = new RetransmitMsgEvent();
        as asVar = retransmitMsgEvent.f52057g;
        asVar.f212333a = appBrandVideoPreviewUI;
        asVar.f212335c = com.tencent.mm.storage.d3.E4(appBrandVideoPreviewUI.f84251s);
        ArrayList arrayList2 = new ArrayList();
        sn0.f0 f0Var = sn0.g0.U0;
        String str = appBrandVideoPreviewUI.f84251s;
        Long l16 = appBrandVideoPreviewUI.f84250r;
        kotlin.jvm.internal.o.d(l16);
        com.tencent.mm.storage.i8 i8VarN = f0Var.n(str, l16.longValue());
        kotlin.jvm.internal.o.d(i8VarN);
        arrayList2.add(i8VarN);
        asVar.f212334b = arrayList2;
        asVar.f212336d = appBrandVideoPreviewUI.f84251s;
        asVar.f212337e = appBrandVideoPreviewUI;
        retransmitMsgEvent.e();
        appBrandVideoPreviewUI.K6(3);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandVideoPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
