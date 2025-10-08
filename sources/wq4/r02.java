package wq4;

/* loaded from: classes7.dex */
public class r02 extends com.tencent.mm.protobuf.e implements lo3 {
    public r02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "reward_product_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, "reward_product_count", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "reward_amount_in_wecoin", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "combo_id", 1, false, null), com.tencent.mm.protobuf.j.c(11, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(12, "combo_finish", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(13, "to_mic_username", 1, false, null), com.tencent.mm.protobuf.j.c(14, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(15, "reward_type", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "reward_ext_info", 6, false, null), com.tencent.mm.protobuf.j.c(19, "prepare_buf", 6, true, null), com.tencent.mm.protobuf.j.c(20, "reward_duration_id", 1, false, null), com.tencent.mm.protobuf.j.c(21, "batch_id", 1, false, null), com.tencent.mm.protobuf.j.c(22, "switch_skin_id", 1, false, null), com.tencent.mm.protobuf.j.b(23, "prepare_buf_infos", 8, true, n02.class, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5891;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivereward";
        lVar.f66574a = this;
        lVar.f66575b = new s02();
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
