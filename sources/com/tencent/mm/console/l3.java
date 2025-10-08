package com.tencent.mm.console;

import android.content.Intent;
import android.os.Handler;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.appcache.h9;
import com.tencent.mm.plugin.appbrand.appcache.j9;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes6.dex */
public class l3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        h9 h9Var;
        Map mapC = null;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "OpenWeApp not coolassist or monkey env, disable hprof dump cmd.", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            String stringExtra = intent.getStringExtra("kContent");
            if (x8.K0(stringExtra)) {
                return;
            }
            new Handler().postDelayed(new l3$$a(), 10000L);
            String str = new String(Base64.decode(stringExtra, 0));
            com.tencent.mm.plugin.appbrand.debugger.k0 k0Var = (com.tencent.mm.plugin.appbrand.debugger.k0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.k0.class);
            if (k0Var == null) {
                return;
            }
            ((com.tencent.mm.plugin.appbrand.debugger.q0) k0Var).getClass();
            if (str.length() == 0) {
                return;
            }
            try {
                mapC = da.c(str, "sysmsg", null);
            } catch (Exception unused) {
            }
            if (mapC == null) {
                ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.plugin.appbrand.debugger.p0(str));
                return;
            }
            String str2 = (String) mapC.get(".sysmsg.$type");
            if ((str2 == null || str2.length() == 0) || (h9Var = (h9) j9.f71218d.get(str2)) == null) {
                return;
            }
            h9Var.b(str, mapC);
        }
    }
}
