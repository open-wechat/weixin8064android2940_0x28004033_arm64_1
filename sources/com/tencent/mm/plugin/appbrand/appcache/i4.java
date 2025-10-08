package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public class i4 implements ea {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4 f71200a;

    public i4(j4 j4Var) {
        this.f71200a = j4Var;
    }

    @Override // k11.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // k11.d
    public void c(String str, k11.c cVar, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LibIncrementalTestCase[incremental]", "MockLibInfo Download Result %s", cVar);
        if (cVar == k11.c.OK) {
            com.tencent.mm.sdk.platformtools.x3.h(new h4(this));
            return;
        }
        o4.r(this.f71200a.f71212d, "Download MockLibInfo Error: " + cVar.name());
    }
}
