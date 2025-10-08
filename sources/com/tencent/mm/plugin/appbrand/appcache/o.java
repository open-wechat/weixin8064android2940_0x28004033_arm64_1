package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class o extends gc1.e {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f71295f = m.f71263s;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f71296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ht4.i0 db6) {
        super(db6, m.f71264t, "AppBrandTestCodeVersionMarkTable", gl.i0.f249978h);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f71296e = db6;
    }

    public final String G0(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        m mVar = new m();
        mVar.field_appId = appId;
        mVar.field_versionType = i16;
        String str = get(mVar, new String[0]) ? mVar.field_versionMd5 : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTestCodeVersionMarkStorage", "getVersion for appId:" + appId + ", versionType:" + i16 + ", return " + str, null);
        return str;
    }

    public final void O0(String appId, int i16, String versionMd5) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(versionMd5, "versionMd5");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTestCodeVersionMarkStorage", "setVersion appId:" + appId + " versionType:" + i16 + " versionMd5:" + versionMd5, null);
        m mVar = new m();
        mVar.field_appId = appId;
        mVar.field_versionType = i16;
        n nVar = new n(mVar, versionMd5);
        long id6 = Thread.currentThread().getId();
        ht4.i0 i0Var = this.f71296e;
        long jB = i0Var.b(id6);
        if (get(mVar, new String[0])) {
            nVar.invoke(mVar);
            super.update(mVar, new String[0]);
        } else {
            nVar.invoke(mVar);
            super.insert(mVar);
        }
        i0Var.h(jB);
    }

    public final void x0(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTestCodeVersionMarkStorage", "clearVersion appId:" + appId + " versionType:" + i16, null);
        m mVar = new m();
        mVar.field_appId = appId;
        mVar.field_versionType = i16;
        super.delete(mVar, new String[0]);
    }
}
