package com.tencent.mm.plugin.appbrand.utils;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes8.dex */
public abstract class y {

    /* renamed from: a */
    public static final String[] f85362a = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};

    public static final kotlinx.coroutines.x0 a(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        androidx.lifecycle.o lifecycle;
        kotlin.jvm.internal.o.g(lVar, "<this>");
        androidx.lifecycle.y lifecycleOwner = lVar.getLifecycleOwner();
        return (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? us4.m.f375432a : androidx.lifecycle.w.a(lifecycle);
    }

    public static final void b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String permission, int i16, String reasonTitle, String reasonMsg, x3 callback) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(reasonTitle, "reasonTitle");
        kotlin.jvm.internal.o.g(reasonMsg, "reasonMsg");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (ue.u.b(com.tencent.mm.sdk.platformtools.a3.f181960a, lVar, permission)) {
            callback.a(h4.f85215e);
            return;
        }
        if (ph5.z.E(f85362a, permission) && eo.h.a(31)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEnvExt", "requestPermissionAsync, request " + permission + " is blocked", null);
            callback.a(ue.u.b(lVar.getF139119d(), lVar, permission) ? h4.f85215e : h4.f85214d);
            return;
        }
        Context f139119d = lVar.getF139119d();
        Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandEnvExt", "requestPermissionAsync, activity is null", null);
            callback.a(h4.f85214d);
            return;
        }
        String appId = lVar.getAppId();
        if (appId == null) {
            appId = "";
        }
        v vVar = new v(i16, appId, permission, callback);
        ib1.e1.a(appId, vVar);
        if (ue.u.a(activity, lVar, permission, i16, reasonTitle, reasonMsg)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEnvExt", "requestPermissionAsync, not need", null);
            ib1.e1.b(appId, vVar);
            callback.a(h4.f85215e);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEnvExt", "requestPermissionAsync, do request, myRequestCode: " + i16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0064 -> B:60:0x00bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0069 -> B:60:0x00bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00a7 -> B:59:0x00b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(com.tencent.mm.plugin.appbrand.jsapi.l r14, java.lang.String[] r15, int r16, java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.y.c(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String[], int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
