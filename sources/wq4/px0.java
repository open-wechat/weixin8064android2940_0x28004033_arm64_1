package wq4;

/* loaded from: classes2.dex */
public class px0 extends com.tencent.mm.protobuf.e implements lo3 {
    public px0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_ID, 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "feedback_type", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "feedback_sub_type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(6, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(7, "sessionBuffer", 1, false, null), com.tencent.mm.protobuf.j.c(8, "live_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "source_type", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "sub_type_list", 8, true, cl4.class, null), com.tencent.mm.protobuf.j.c(11, "export_id", 1, false, null), com.tencent.mm.protobuf.j.c(12, "satisfaction_quest_sub_type", 2, false, 0)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3912;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfeedback";
        lVar.f66574a = this;
        lVar.f66575b = new qx0();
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
