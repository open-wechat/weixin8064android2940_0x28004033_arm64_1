package com.tencent.mm.booter;

import com.tencent.mm.autogen.events.ExDeviceIBeaconPushRefreshUIEvent;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import wq4.ao3;
import wq4.do3;
import wq4.u13;

/* loaded from: classes8.dex */
public class j2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dv0.k0 f60496d;

    public j2(k2 k2Var, dv0.k0 k0Var) {
        this.f60496d = k0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            u13 u13Var = (u13) this.f60496d.f216361e.f66621b.f66604a;
            if (u13Var.f411225g == 0) {
                do3 do3Var = u13Var.f411222d;
                ao3 ao3Var = u13Var.f411224f;
                String str2 = do3Var.f397469d + "," + do3Var.f397470e + "," + do3Var.f397471f + "," + do3Var.f397472g + "," + ao3Var.f394936d + "," + ao3Var.f394937e + "," + ao3Var.f394938f;
                String str3 = (String) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_LAST_BEACONINFO_STRING, null);
                boolean z16 = x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                String[] strArrSplit = str3.split(",");
                Boolean bool = Boolean.FALSE;
                for (String str4 : strArrSplit) {
                    if (str4.equals(ao3Var.f394936d + ao3Var.f394937e + ao3Var.f394938f)) {
                        bool = Boolean.TRUE;
                    }
                }
                if (bool.booleanValue()) {
                    n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, "");
                } else {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.c(12653, 1, 1);
                    g0Var.c(12653, 2, 1);
                    n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, str2);
                }
            } else {
                n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, "");
            }
        } else {
            n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, "");
        }
        n8.b().getClass();
        rg0.j1.i();
        rg0.j1.b().y();
        new ExDeviceIBeaconPushRefreshUIEvent().e();
        l2.f60512g = Boolean.FALSE;
        n8.e().s(1708, this);
    }
}
