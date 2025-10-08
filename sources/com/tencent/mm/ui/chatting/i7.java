package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189610d;

    public i7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189610d = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wxd930c3b7cf7c92e6";
        w0Var.f275960f = "pages/device-discovery/device-discovery.html";
        w0Var.f275956d = 0;
        w0Var.f275954c = 0;
        w0Var.f275967k = 1112;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f189610d.getContext(), w0Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
