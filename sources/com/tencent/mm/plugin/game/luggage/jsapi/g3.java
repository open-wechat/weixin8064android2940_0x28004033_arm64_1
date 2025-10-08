package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;

/* loaded from: classes11.dex */
public final class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f131238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f131239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f131240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dv2.b f131241g;

    public g3(j3 j3Var, Context context, String str, dv2.b bVar) {
        this.f131238d = j3Var;
        this.f131239e = context;
        this.f131240f = str;
        this.f131241g = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String pkgName = this.f131240f;
        kotlin.jvm.internal.o.f(pkgName, "$pkgName");
        dv2.b bVar = this.f131241g;
        String field_patchPath = bVar.field_patchPath;
        kotlin.jvm.internal.o.f(field_patchPath, "field_patchPath");
        j3.f(this.f131238d, this.f131239e, pkgName, field_patchPath, bVar);
    }
}
