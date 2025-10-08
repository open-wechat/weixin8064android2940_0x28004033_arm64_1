package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.plugin.appbrand.appusage.t2;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes8.dex */
public final class e implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e f80336d = new e();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        Object[] objArr = new Object[3];
        boolean z16 = false;
        objArr[0] = str;
        objArr[1] = u0Var != null ? Integer.valueOf(u0Var.f264843b) : null;
        objArr[2] = u0Var != null ? u0Var.f264845d : null;
        m2.j("MicroMsg.AppBrandTeenModeReporter", "starAppStorage onNotifyChanged event: %s, eventId: %s, eventData.obj: %s", objArr);
        if (u0Var != null && u0Var.f264843b == 2) {
            Object obj = u0Var.f264845d;
            if (obj instanceof t2) {
                o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appusage.AppBrandStarAppStorage.AppBrandStarAppRecord");
                k kVar = k.f80342a;
                ((t0) t0.f344539d).b(new c((t2) obj), "AppBrandTeenModeReporter");
                return;
            }
            return;
        }
        if (u0Var != null && u0Var.f264843b == 5) {
            z16 = true;
        }
        if (z16) {
            Object obj2 = u0Var.f264845d;
            if (obj2 instanceof t2) {
                o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appusage.AppBrandStarAppStorage.AppBrandStarAppRecord");
                k kVar2 = k.f80342a;
                ((t0) t0.f344539d).b(new d((t2) obj2), "AppBrandTeenModeReporter");
            }
        }
    }
}
