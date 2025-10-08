package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;

/* loaded from: classes8.dex */
public class g5 implements de5.j {
    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "PkgNetworkOpt.triggerPreConnect";
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            try {
                str = AppBrandGlobalSystemConfig.b().f72795r;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PkgNetworkOpt", e16, "triggerPreConnect", new Object[0]);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            j5.a(str);
        } finally {
            j5.f71213a = false;
        }
    }
}
