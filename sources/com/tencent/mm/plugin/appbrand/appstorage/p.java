package com.tencent.mm.plugin.appbrand.appstorage;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String key, long j16, String appId) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(appId, "appId");
        return key + '#' + j16 + '#' + appId;
    }

    public final boolean b(SharedPreferences sharedPreferences, long j16, String appId) {
        kotlin.jvm.internal.o.g(sharedPreferences, "sharedPreferences");
        kotlin.jvm.internal.o.g(appId, "appId");
        String strA = a("keyHadFinishTransfer", j16, appId);
        r4 r4VarM = r4.M("AppBrandKVStorageTransfer");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        if (!r4VarM.getBoolean(strA, false)) {
            boolean z16 = sharedPreferences.getBoolean(strA, false);
            if (z16 && !r4VarM.getBoolean(strA, false)) {
                r4VarM.putBoolean(strA, z16);
            }
            if (!z16) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(SharedPreferences sharedPreferences, long j16, String appId) {
        kotlin.jvm.internal.o.g(sharedPreferences, "sharedPreferences");
        kotlin.jvm.internal.o.g(appId, "appId");
        String strA = a("hadTransferToMMKV", j16, appId);
        r4 r4VarM = r4.M("AppBrandKVStorageTransfer");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        if (!r4VarM.getBoolean(strA, false)) {
            boolean z16 = sharedPreferences.getBoolean(strA, false);
            if (z16 && !r4VarM.getBoolean(strA, false)) {
                r4VarM.putBoolean(strA, z16);
            }
            if (!z16) {
                return false;
            }
        }
        return true;
    }
}
