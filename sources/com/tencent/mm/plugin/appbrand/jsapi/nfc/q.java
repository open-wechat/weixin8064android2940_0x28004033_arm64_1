package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f77548d;

    public q(r rVar) {
        this.f77548d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        boolean z17;
        r rVar = this.f77548d;
        synchronized (rVar.f77558t) {
            z16 = rVar.f77559u;
            if (!z16) {
                rVar.f77559u = true;
            }
        }
        if (z16) {
            m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE onStartHCEOvertime has finished, return", null);
            return;
        }
        synchronized (d.class) {
            z17 = d.f77529b;
        }
        if (z17) {
            m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE onStartHCEOvertime has stop, return", null);
            return;
        }
        m2.j("MicroMsg.JsApiNFCStartHCE", "start HCEService overtime, expect time limit: %d seconds", 10);
        synchronized (d.class) {
            d.f77529b = true;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = rVar.f77552n;
        if (lVar != null) {
            b61.c.a(lVar.getAppId(), 13007, -2);
        }
        HashMap map = new HashMap();
        map.put("errCode", 13007);
        rVar.D(v.a(rVar, 13007, "fail: start HCEService failed", map));
    }
}
