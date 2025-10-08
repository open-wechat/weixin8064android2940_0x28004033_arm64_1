package com.tencent.mm.plugin.appbrand.task;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public final class e extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f83820d = new ConcurrentHashMap();

    public static void aa(e eVar, String str, LaunchParcel launchParcel, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            launchParcel = null;
        }
        eVar.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        m2.j("MicroMsg.AppBrandLaunchParcelStoreService", "[" + eVar.hashCode() + "]remove(instanceId:" + str + ')', null);
        ConcurrentHashMap concurrentHashMap = eVar.f83820d;
        if (launchParcel != null) {
            concurrentHashMap.remove(str, launchParcel);
        } else {
            concurrentHashMap.remove(str);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("MicroMsg.AppBrandLaunchParcelStoreService", "[" + hashCode() + "]onAccountReleased", null);
        this.f83820d.clear();
    }
}
