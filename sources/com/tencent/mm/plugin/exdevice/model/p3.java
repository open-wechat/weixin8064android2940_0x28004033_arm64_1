package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import dl.j20;

/* loaded from: classes10.dex */
public class p3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public static final p3 f93500d = new p3();

    public static void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WearHardDeviceLogic", "publish auth response deviceId=%s | isSuccess=%b", str, Boolean.valueOf(z16));
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 8;
        j20Var.f213228b = z16;
        j20Var.f213229c = str;
        wearHardDeviceEvent.e();
    }

    public static void b(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WearHardDeviceLogic", "publish register response deviceId=%s | isSuccess=%b", str, Boolean.valueOf(z16));
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 2;
        j20Var.f213228b = z16;
        j20Var.f213229c = str;
        wearHardDeviceEvent.e();
    }

    public static void c(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WearHardDeviceLogic", "publish send response deviceId=%s | isSuccess=%b", str, Boolean.valueOf(z16));
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 5;
        j20Var.f213228b = z16;
        j20Var.f213229c = str;
        wearHardDeviceEvent.e();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof k2) {
            rg0.j1.n().f345592b.s(541, this);
            k2 k2Var = (k2) n1Var;
            if (i16 == 0 && i17 == 0) {
                a(k2Var.f93416f, true);
                return;
            } else {
                a(k2Var.f93416f, false);
                return;
            }
        }
        if (n1Var instanceof p2) {
            rg0.j1.n().f345592b.s(538, this);
            p2 p2Var = (p2) n1Var;
            if (i16 == 0 && i17 == 0) {
                c(p2Var.f93499f, true);
            } else {
                c(p2Var.f93499f, false);
            }
        }
    }
}
