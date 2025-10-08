package wq4;

/* loaded from: classes2.dex */
public class nt1 extends com.tencent.mm.protobuf.e implements lo3 {
    public nt1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "anchor_finderusername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "item", 8, false, ur1.class, null), com.tencent.mm.protobuf.j.c(6, "method_id", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "object_id", 3, false, new Long(0L))});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 7583;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivemodlotterymethod";
        lVar.f66574a = this;
        lVar.f66575b = new ot1();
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
