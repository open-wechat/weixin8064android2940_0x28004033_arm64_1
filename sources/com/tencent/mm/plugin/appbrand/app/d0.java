package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public final class d0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f70709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f70710e;

    public d0(String str, String str2) {
        this.f70709d = str;
        this.f70710e = str2;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().g(this.f70709d);
        if (jVar == null) {
            return;
        }
        jVar.f29161f = new c0(this.f70710e);
    }
}
