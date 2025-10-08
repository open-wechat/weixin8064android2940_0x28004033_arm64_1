package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class e3 implements xf5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f131215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j3 f131216b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f131217c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131218d;

    public e3(String str, j3 j3Var, Context context, String str2) {
        this.f131215a = str;
        this.f131216b = j3Var;
        this.f131217c = context;
        this.f131218d = str2;
    }

    @Override // xf5.b
    public void a(String str, String str2, boolean z16) throws Throwable {
        dv2.b bVar = new dv2.b();
        bVar.field_patchPath = str2;
        bVar.field_taskStatus = 1;
        bVar.field_isServerPatch = true;
        String str3 = this.f131215a;
        bVar.field_pkgName = str3;
        j3 j3Var = this.f131216b;
        j3Var.j(j3Var.f131282e, bVar);
        bVar.field_startTime = System.currentTimeMillis();
        ((dv2.a) bv4.n0.c(dv2.a.class)).pg(bVar);
        Context context = this.f131217c;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        j3.f(j3Var, context, str3, this.f131218d, bVar);
    }

    @Override // xf5.b
    public void b(String str, int i16, boolean z16) throws JSONException {
        this.f131216b.i(this.f131215a, "download_patch_failed");
    }

    @Override // xf5.b
    public void c(String str, long j16, long j17) {
    }
}
