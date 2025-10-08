package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import dl.b7;
import wq4.qh5;
import wq4.y44;
import wq4.z44;

/* loaded from: classes8.dex */
public final class g implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ k f93360d;

    public g(k kVar) {
        this.f93360d = kVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        byte[] byteArray;
        n1Var.setHasCallbackToQueue(true);
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        k kVar = this.f93360d;
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "cdnMsg, onSceneEnd, errType(%d) errCode(%d) errMsg(%s). release %b", numValueOf, numValueOf2, str, Boolean.valueOf(kVar.f93408j));
        q2 q2Var = (q2) n1Var;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("ExDeviceSendIotLogic", "onSceneEnd, errType(%d) errCode(%d) errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (kVar.f93408j) {
                return;
            }
            if (i17 == -125) {
                z44 z44Var = q2Var.K().f406435f;
                NetworkDeviceInfo networkDeviceInfo = q2Var.f93504f;
                if (z44Var == null || kotlin.jvm.internal.o.b(q2Var.K().f406435f.f415732d, "")) {
                    p.l(networkDeviceInfo.f62743d, "send_data_failed");
                } else {
                    p.m(networkDeviceInfo.f62743d, "send_data_failed", q2Var.K().f406435f.toByteArray());
                }
            } else {
                z44 z44Var2 = q2Var.K().f406435f;
                NetworkDeviceInfo networkDeviceInfo2 = q2Var.f93504f;
                if (z44Var2 == null || kotlin.jvm.internal.o.b(q2Var.K().f406435f.f415732d, "")) {
                    p.l(networkDeviceInfo2.f62743d, "send_data_failed");
                } else {
                    p.m(networkDeviceInfo2.f62743d, "send_data_failed", q2Var.K().f406435f.toByteArray());
                }
            }
            l3.Ca().x0(kVar.f93399a);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "cdn navigate_to_miniprogram: " + q2Var.K().f406433d, null);
        boolean z16 = q2Var.K().f406433d;
        NetworkDeviceInfo networkDeviceInfo3 = q2Var.f93504f;
        if (!z16) {
            z44 z44Var3 = q2Var.K().f406435f;
            qh5 qh5Var = q2Var.K().f406436g;
            com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "cdn wordingInfo: " + z44Var3 + ", ssv: " + qh5Var, null);
            String str2 = networkDeviceInfo3.f62743d;
            byte[] byteArray2 = z44Var3 != null ? z44Var3.toByteArray() : null;
            byteArray = qh5Var != null ? qh5Var.toByteArray() : null;
            ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = new ExDeviceSendDataToNetworkDeviceStateEvent();
            b7 b7Var = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
            b7Var.f212381a = "send_data_sucess";
            b7Var.f212383c = str2;
            b7Var.f212384d = byteArray2;
            b7Var.f212386f = byteArray;
            exDeviceSendDataToNetworkDeviceStateEvent.e();
            return;
        }
        y44 y44Var = q2Var.K().f406434e;
        String str3 = y44Var.f414893e;
        String str4 = y44Var.f414894f;
        int i18 = y44Var.f414895g;
        String str5 = y44Var.f414892d;
        z44 z44Var4 = q2Var.K().f406435f;
        qh5 qh5Var2 = q2Var.K().f406436g;
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "mfr appid: " + str3 + ", path: " + str4 + ", env: " + i18 + ", args:" + str5, null);
        String str6 = networkDeviceInfo3.f62743d;
        byte[] byteArray3 = z44Var4 != null ? z44Var4.toByteArray() : null;
        byte[] byteArray4 = y44Var.toByteArray();
        byteArray = qh5Var2 != null ? qh5Var2.toByteArray() : null;
        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent2 = new ExDeviceSendDataToNetworkDeviceStateEvent();
        b7 b7Var2 = exDeviceSendDataToNetworkDeviceStateEvent2.f51513g;
        b7Var2.f212381a = "send_data_sucess";
        b7Var2.f212383c = str6;
        b7Var2.f212385e = byteArray4;
        b7Var2.f212384d = byteArray3;
        b7Var2.f212386f = byteArray;
        exDeviceSendDataToNetworkDeviceStateEvent2.e();
    }
}
