package com.tencent.mm.storage;

/* loaded from: classes4.dex */
public final class u extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183804e = {ht4.l0.getCreateSQLs(r.f183711r, "BizAdInfo")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f183805f = {"CREATE  INDEX IF NOT EXISTS biz_exposeTime_index ON BizAdInfo ( exposeTime ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f183806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(xu4.a0 db6) {
        super(db6, r.f183711r, "BizAdInfo", f183805f);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f183806d = db6;
    }

    public final boolean G0(r info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (get(info, new String[0])) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "insertOrUpdate exist", null);
            return false;
        }
        boolean zInsertNotify = super.insertNotify(info, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "insertOrUpdate ret=" + zInsertNotify, null);
        ah0.v.J(null, new s(this));
        return zInsertNotify;
    }

    public final void x0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "deleteTable start", null);
        this.f183806d.i("BizAdInfo", "delete from BizAdInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "deleteTable end", null);
    }
}
