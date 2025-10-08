package com.tencent.mm.plugin.appbrand.launching.teenmode;

import com.tencent.mm.plugin.appbrand.appusage.t2;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f80334d;

    public c(t2 t2Var) {
        this.f80334d = t2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = k.f80342a;
        t2 t2Var = this.f80334d;
        kVar.a(t2Var.field_username, t2Var.field_versionType);
    }
}
