package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.plugin.appbrand.appusage.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f80335d;

    public d(t2 t2Var) {
        this.f80335d = t2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = k.f80342a;
        t2 t2Var = this.f80335d;
        String str = t2Var.field_username;
        int i16 = t2Var.field_versionType;
        if (!(str == null || str.length() == 0)) {
            HashMap map = k.f80343b;
            map.remove(kVar.b(str, i16));
            m2.j("MicroMsg.AppBrandTeenModeReporter", "removeCollection %s, %d, %d", str, Integer.valueOf(i16), Integer.valueOf(map.size()));
        }
        k.c(t2Var.field_username);
    }
}
