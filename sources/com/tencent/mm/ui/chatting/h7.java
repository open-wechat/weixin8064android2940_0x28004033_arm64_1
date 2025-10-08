package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.y44;

/* loaded from: classes10.dex */
public final class h7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189588d;

    public h7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189588d = chattingSendDataToDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$confirmListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f189588d;
        NetworkDeviceInfo networkDeviceInfo = chattingSendDataToDeviceUI.f186615u1;
        if (networkDeviceInfo == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$confirmListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, chattingSendDataToDeviceUI.A1);
        String str2 = chattingSendDataToDeviceUI.C1;
        if (zB) {
            String str3 = chattingSendDataToDeviceUI.f186594e;
            try {
                str = str2;
                try {
                    ChattingSendDataToDeviceUI.S6(chattingSendDataToDeviceUI, chattingSendDataToDeviceUI.D1, null, null, null, 8, null);
                    chattingSendDataToDeviceUI.P6(3);
                    ExDeviceSendDataToNetworkDeviceEvent exDeviceSendDataToNetworkDeviceEvent = new ExDeviceSendDataToNetworkDeviceEvent();
                    dl.z6 z6Var = exDeviceSendDataToNetworkDeviceEvent.f51511g;
                    z6Var.f214709a = networkDeviceInfo.f62743d;
                    z6Var.f214710b = networkDeviceInfo.f62744e;
                    z6Var.f214712d = chattingSendDataToDeviceUI.f186621x0;
                    z6Var.f214711c = networkDeviceInfo.f62747h;
                    z6Var.f214716h = networkDeviceInfo.f62751o;
                    z6Var.f214717i = networkDeviceInfo.f62752p;
                    boolean z16 = chattingSendDataToDeviceUI.N;
                    if (z16) {
                        z6Var.f214714f = chattingSendDataToDeviceUI.Q;
                        z6Var.f214715g = z16;
                    } else {
                        z6Var.f214713e = chattingSendDataToDeviceUI.U;
                        z6Var.f214718j = chattingSendDataToDeviceUI.f186599l1;
                        z6Var.f214719k = chattingSendDataToDeviceUI.f186605p1;
                    }
                    exDeviceSendDataToNetworkDeviceEvent.e();
                    if (!exDeviceSendDataToNetworkDeviceEvent.f51512h.f212285a) {
                        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = new ExDeviceSendDataToNetworkDeviceStateEvent();
                        exDeviceSendDataToNetworkDeviceStateEvent.f51513g.f212381a = str;
                        exDeviceSendDataToNetworkDeviceStateEvent.e();
                        com.tencent.mm.sdk.platformtools.m2.e(str3, " e.result.isSuccess is false, send fail!", null);
                    }
                } catch (Exception e16) {
                    e = e16;
                    ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent2 = new ExDeviceSendDataToNetworkDeviceStateEvent();
                    exDeviceSendDataToNetworkDeviceStateEvent2.f51513g.f212381a = str;
                    exDeviceSendDataToNetworkDeviceStateEvent2.e();
                    com.tencent.mm.sdk.platformtools.m2.e(str3, "send to device item click exception %s", e);
                    ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$confirmListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            } catch (Exception e17) {
                e = e17;
                str = str2;
            }
        } else if (kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, str2) || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, chattingSendDataToDeviceUI.E1) || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, chattingSendDataToDeviceUI.B1) || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, chattingSendDataToDeviceUI.F1)) {
            if (chattingSendDataToDeviceUI.f186607q1 == null && chattingSendDataToDeviceUI.f186624y0 != null) {
                j11.w0 w0Var = new j11.w0();
                y44 y44Var = chattingSendDataToDeviceUI.f186624y0;
                w0Var.f275952b = y44Var != null ? y44Var.f414893e : null;
                kotlin.jvm.internal.o.d(y44Var);
                w0Var.f275960f = y44Var.f414894f;
                y44 y44Var2 = chattingSendDataToDeviceUI.f186624y0;
                kotlin.jvm.internal.o.d(y44Var2);
                w0Var.f275956d = y44Var2.f414895g;
                y44 y44Var3 = chattingSendDataToDeviceUI.f186624y0;
                kotlin.jvm.internal.o.d(y44Var3);
                w0Var.f275954c = y44Var3.f414895g;
                try {
                    y44 y44Var4 = chattingSendDataToDeviceUI.f186624y0;
                    kotlin.jvm.internal.o.d(y44Var4);
                    w0Var.f275965i = new g7(new JSONObject(y44Var4.f414892d));
                } catch (JSONException unused) {
                }
                j11.p0 p0Var = w0Var.f275965i;
                kotlin.jvm.internal.o.d(p0Var);
                p0Var.a();
                w0Var.f275967k = 1226;
                ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(chattingSendDataToDeviceUI.getContext(), w0Var);
            }
            chattingSendDataToDeviceUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI$confirmListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
