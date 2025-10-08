package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f70724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f70725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f70726f;

    public e0(String str, com.tencent.mm.vfs.r6 r6Var, com.tencent.mm.vfs.r6 r6Var2) {
        this.f70724d = str;
        this.f70725e = r6Var;
        this.f70726f = r6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.vfs.r6 r6Var = this.f70725e;
        String str = this.f70724d;
        com.tencent.mm.plugin.appbrand.jsapi.file.g.a(str, "saved_temp", r6Var);
        com.tencent.mm.plugin.appbrand.jsapi.file.g.a(str, "normal_none_flatten", this.f70726f);
    }
}
