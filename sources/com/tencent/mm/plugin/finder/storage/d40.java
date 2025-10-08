package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes4.dex */
public final class d40 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119514e = {ht4.l0.getCreateSQLs(c40.I, "FinderMapPoiInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d40(ht4.i0 db6) {
        super(db6, c40.I, "FinderMapPoiInfo", gl.p4.f251760t);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = c40.I;
        this.f119515d = db6;
    }

    public final c40 G0(String poiId) {
        kotlin.jvm.internal.o.g(poiId, "poiId");
        lt4.d0 d0VarI = gl.p4.f251758r.i();
        d0VarI.f300465d = gl.p4.f251759s.j(poiId);
        d0VarI.f300464c = "MicroMsg.SDK.BaseFinderMapPoiInfo";
        return (c40) d0VarI.a().o(this.f119515d, c40.class);
    }

    public final void x0(c40 c40Var) {
        kotlin.jvm.internal.o.g(c40Var, "new");
        String field_poiId = c40Var.field_poiId;
        kotlin.jvm.internal.o.f(field_poiId, "field_poiId");
        c40 c40VarG0 = G0(field_poiId);
        ht4.i0 i0Var = this.f119515d;
        if (c40VarG0 != null) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(c40Var.field_poiId), "MicroMsg.SDK.BaseFinderMapPoiInfo");
            cVar.f294028d = c40Var;
            new it4.e(c40Var, cVar, gl.p4.H, "MicroMsg.SDK.BaseFinderMapPoiInfo").a(i0Var);
        } else {
            kt4.c cVar2 = new kt4.c(kt4.b.f294020c, String.valueOf(c40Var.field_poiId), "MicroMsg.SDK.BaseFinderMapPoiInfo");
            cVar2.f294028d = c40Var;
            new it4.c(c40Var, true, cVar2, gl.p4.H, "MicroMsg.SDK.BaseFinderMapPoiInfo").a(i0Var);
        }
    }
}
