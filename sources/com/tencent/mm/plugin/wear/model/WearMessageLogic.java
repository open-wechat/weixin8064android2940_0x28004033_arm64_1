package com.tencent.mm.plugin.wear.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class WearMessageLogic extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f171372a = a3.f181961b + ".wear.message";

    public WearMessageLogic() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.wear.message");
        if (eo.h.a(33)) {
            a3.f181960a.registerReceiver(this, intentFilter, f171372a, null);
        } else {
            a3.f181960a.registerReceiver(this, intentFilter, f171372a, null, 2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).ga(hj1.b.f262054i, com.tencent.mm.plugin.appbrand.ad.jsapi.r.CTRL_INDEX);
        if (intent.getAction().equals("com.tencent.mm.wear.message")) {
            Bundle extras = intent.getExtras();
            int i16 = extras.getInt("key_connecttype");
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 == 3) {
                        g.ya().a(new y(this, null));
                        return;
                    }
                    return;
                } else {
                    x xVar = new x(this, null);
                    xVar.f171434d = extras.getInt("key_funid");
                    xVar.f171435e = extras.getInt("key_sessionid");
                    xVar.f171436f = extras.getByteArray("key_data");
                    g.ya().a(xVar);
                    return;
                }
            }
            w wVar = new w(this, null);
            wVar.f171430d = i16;
            wVar.f171431e = extras.getInt("key_funid");
            wVar.f171432f = extras.getInt("key_sessionid");
            wVar.f171433g = extras.getByteArray("key_data");
            g.aa().requireAccountInitialized();
            fh4.b bVar = (fh4.b) g.aa().f171387d.f229402a.get(Integer.valueOf(wVar.f171431e));
            if (bVar != null ? bVar.e(wVar.f171431e) : false) {
                x3.h(wVar);
                return;
            }
            ot4.d.b(wVar, "WearHttpMessageTask_" + wVar.f171431e);
        }
    }
}
