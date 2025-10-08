package com.tencent.mm.plugin.appbrand.keepalive;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes11.dex */
final class i implements com.tencent.mm.ipcinvoker.j {
    private i() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        d dVar;
        boolean z16;
        e eVar = e.f79219b;
        String string = ((IPCString) obj).toString();
        eVar.getClass();
        if (!TextUtils.isEmpty(string)) {
            synchronized (eVar.f79220a) {
                dVar = (d) eVar.f79220a.get(string);
            }
            if (dVar == null) {
                m2.s("MicroMsg.AppBrandKeepAliveMMSavior", "unbindKeepAliveService not had connector of %s", string);
            } else {
                synchronized (dVar) {
                    z16 = true;
                    dVar.f79216a--;
                    dVar.f79216a = Math.max(0, dVar.f79216a);
                    if (dVar.f79216a != 0) {
                        z16 = false;
                    }
                }
                if (z16) {
                    m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "unbindKeepAliveService, processName:%s", dVar.f79217b);
                    try {
                        a3.f181960a.unbindService(dVar.f79218c);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "unbindKeepAliveService exp:%s", e16);
                    }
                }
            }
        }
        try {
            rVar.a(IPCVoid.f64407d);
        } catch (SecurityException unused) {
        }
    }
}
