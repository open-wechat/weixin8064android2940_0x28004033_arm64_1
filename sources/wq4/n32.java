package wq4;

/* loaded from: classes7.dex */
public class n32 extends com.tencent.mm.protobuf.e implements lo3 {
    public n32() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(4, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(7, "product_id", 1, false, null), com.tencent.mm.protobuf.j.c(8, "skin_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "custom_text", 1, false, null), com.tencent.mm.protobuf.j.c(10, "text_op_type", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "need_switch_skin", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(12, "gift_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "component_key_list", 1, true, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8655;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveswitchgiftskin";
        lVar.f66574a = this;
        lVar.f66575b = new o32();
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
