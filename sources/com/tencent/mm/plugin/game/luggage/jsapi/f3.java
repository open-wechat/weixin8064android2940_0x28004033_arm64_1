package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;

/* loaded from: classes11.dex */
public final class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f131224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f131225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f131226f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dv2.b f131227g;

    public f3(j3 j3Var, Context context, String str, dv2.b bVar) {
        this.f131224d = j3Var;
        this.f131225e = context;
        this.f131226f = str;
        this.f131227g = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String pkgName = this.f131226f;
        kotlin.jvm.internal.o.f(pkgName, "$pkgName");
        dv2.b bVar = this.f131227g;
        String field_patchPath = bVar.field_patchPath;
        kotlin.jvm.internal.o.f(field_patchPath, "field_patchPath");
        j3.f(this.f131224d, this.f131225e, pkgName, field_patchPath, bVar);
    }
}
