package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f80337d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = k.f80342a;
        w2 w2Var = (w2) h9.Ma(w2.class);
        ArrayList<AppBrandRecentTaskInfo> arrayListT0 = w2Var != null ? w2Var.t0(Integer.MAX_VALUE, x5.ASC) : null;
        Object[] objArr = new Object[1];
        objArr[0] = arrayListT0 != null ? Integer.valueOf(arrayListT0.size()) : null;
        m2.j("MicroMsg.AppBrandTeenModeReporter", "checkRemovedCollection allCollection: %d", objArr);
        HashMap map = k.f80343b;
        if (arrayListT0 != null) {
            for (AppBrandRecentTaskInfo appBrandRecentTaskInfo : arrayListT0) {
                k kVar2 = k.f80342a;
                String username = appBrandRecentTaskInfo.f71954d;
                o.f(username, "username");
                String strB = kVar2.b(username, appBrandRecentTaskInfo.f71956f);
                m2.j("MicroMsg.AppBrandTeenModeReporter", "checkRemovedCollection key: %s", strB);
                if (map.containsKey(strB)) {
                    map.remove(strB);
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m2.j("MicroMsg.AppBrandTeenModeReporter", "checkRemovedCollection needRemove key: %s", entry.getKey());
            k.c(((a) entry.getValue()).f80332a);
        }
        kVar.e(arrayListT0);
    }
}
