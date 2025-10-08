package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class b0 implements h9, e {
    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("appId");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        int intExtra = intent.getIntExtra("versionType", 0);
        com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
        Objects.requireNonNull(stringExtra);
        s0VarB.s(stringExtra, intExtra);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.h9
    public void b(String str, Map map) {
        if (DebuggerShell.f73159d) {
            String str2 = (String) map.get(".sysmsg.AppBrandForceKill.AppId");
            int iO = x8.O((String) map.get(".sysmsg.AppBrandForceKill.VersionType"), 0);
            if (x8.K0(str2)) {
                return;
            }
            com.tencent.mm.plugin.appbrand.task.s0.B().s(str2, iO);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public String name() {
        return "ForceKillAppNotify";
    }
}
