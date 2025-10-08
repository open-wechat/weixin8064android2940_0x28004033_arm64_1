package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import rg0.j1;

/* loaded from: classes6.dex */
public class b extends k2 {
    public b(g gVar) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
            wepkgNotifyEvent.f52338g.f214538a = 3;
            wepkgNotifyEvent.e();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
            wepkgNotifyEvent.f52338g.f214538a = 5;
            wepkgNotifyEvent.e();
        }
    }
}
