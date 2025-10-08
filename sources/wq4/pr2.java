package wq4;

/* loaded from: classes2.dex */
public class pr2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public pr2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(5, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(6, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(8, "tab_tips_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "tab_tips_by_pass_info", 6, false, null), com.tencent.mm.protobuf.j.c(10, "request_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(11, "tab_type", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "client_prefetch_data", 8, false, w96.class, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 7017;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findertopstoryflow";
        lVar.f66574a = this;
        lVar.f66575b = new qr2();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
