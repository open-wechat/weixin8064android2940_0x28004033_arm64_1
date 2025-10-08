package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.ac;

/* loaded from: classes8.dex */
public final class a7 implements com.tencent.mm.app.r2, ac {

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f71981f;

    /* renamed from: d, reason: collision with root package name */
    public final String f71979d = String.valueOf(hashCode());

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f71980e = true;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f71982g = new AtomicBoolean(true);

    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (rg0.j1.a()) {
            String strG = yy0.j1.g(addMsgInfo.f66635a.f395287h);
            if (x8.K0(strG)) {
                return;
            }
            ah0.v.N(this.f71979d, new x6(this, strG));
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", "fetchStartAndHistory", null);
        c1 c1VarG0 = c1.G0();
        boolean z16 = x8.f182599a;
        c1VarG0.s0(System.currentTimeMillis(), true, null, 4, 0);
    }

    public final List f(Map map, String str) {
        int iO = x8.O((String) map.get(str + ".DeleteCount"), 0);
        ArrayList arrayList = new ArrayList();
        if (iO > 0) {
            int i16 = 0;
            while (i16 < iO) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(".DeleteList.DeleteAppInfo");
                sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                String string = sb6.toString();
                String str2 = (String) map.get(string + ".UserName");
                String str3 = (String) map.get(string + ".AppID");
                int iO2 = x8.O((String) map.get(string + ".AppType"), 0);
                boolean z16 = true;
                if (!(str2 == null || str2.length() == 0)) {
                    if (str3 != null && str3.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        arrayList.add(new v6(str2, str3, iO2));
                    }
                }
                i16++;
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", "onAppBackground", null);
            this.f71980e = true;
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", "onAppForeground", null);
            this.f71980e = false;
            if (this.f71981f) {
                this.f71981f = false;
                ah0.v.N(this.f71979d, new z6(this));
            }
        }
    }
}
