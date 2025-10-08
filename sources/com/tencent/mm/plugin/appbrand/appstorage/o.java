package com.tencent.mm.plugin.appbrand.appstorage;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class o {

    /* renamed from: a */
    public static final o f71886a = new o();

    public final int a(String appId) {
        int i16;
        kotlin.jvm.internal.o.g(appId, "appId");
        long jLongValue = new rj.v(((s11.e) bv4.n0.c(s11.e.class)).t3(appId)).longValue();
        if (r4.G().getBoolean("hadTransferToEncryptMMKV#" + jLongValue + '#' + appId, false)) {
            r4 r4VarG = r4.G();
            StringBuilder sb6 = new StringBuilder("keyHadFinishTransferToEncryptMMKV#");
            sb6.append(jLongValue);
            sb6.append('#');
            sb6.append(appId);
            i16 = r4VarG.getBoolean(sb6.toString(), false) ? 5 : 4;
        } else {
            SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
            p pVar = r.f71901e;
            kotlin.jvm.internal.o.d(sharedPreferencesD);
            i16 = pVar.b(sharedPreferencesD, jLongValue, appId) ? 2 : (!pVar.c(sharedPreferencesD, jLongValue, appId) || s.f71910a.a()) ? 1 : 3;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKVStorageScheme", "getStorageScheme:" + i16, null);
        return i16;
    }
}
