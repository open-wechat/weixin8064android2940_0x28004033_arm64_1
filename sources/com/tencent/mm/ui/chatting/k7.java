package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.qh5;

/* loaded from: classes8.dex */
public final class k7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189680d;

    public k7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189680d = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f189680d;
        qh5 qh5Var = chattingSendDataToDeviceUI.f186607q1;
        w0Var.f275952b = qh5Var != null ? qh5Var.f408277e : null;
        w0Var.f275960f = qh5Var != null ? qh5Var.f408278f : null;
        try {
            qh5 qh5Var2 = chattingSendDataToDeviceUI.f186607q1;
            kotlin.jvm.internal.o.d(qh5Var2);
            w0Var.f275965i = new j7(new JSONObject(qh5Var2.f408279g));
        } catch (JSONException unused) {
        }
        w0Var.f275956d = 0;
        w0Var.f275954c = 2;
        w0Var.f275967k = 1226;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(chattingSendDataToDeviceUI.getContext(), w0Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
