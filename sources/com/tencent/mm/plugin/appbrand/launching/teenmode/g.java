package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes8.dex */
public final class g implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g f80338d = new g();

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        Object[] objArr = new Object[3];
        boolean z16 = false;
        objArr[0] = str;
        objArr[1] = u0Var != null ? Integer.valueOf(u0Var.f264843b) : null;
        objArr[2] = u0Var != null ? u0Var.f264845d : null;
        m2.j("MicroMsg.AppBrandTeenModeReporter", "collectionStorage onNotifyChanged event: %s, eventId: %s, eventData.obj: %s", objArr);
        if (u0Var != null && u0Var.f264843b == 3) {
            z16 = true;
        }
        if (z16 && o.b(str, "batch") && u0Var.f264845d == null) {
            k kVar = k.f80342a;
            ((t0) t0.f344539d).b(f.f80337d, "AppBrandTeenModeReporter");
        }
    }
}
