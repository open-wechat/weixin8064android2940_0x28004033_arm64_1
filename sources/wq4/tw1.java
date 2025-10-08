package wq4;

/* loaded from: classes7.dex */
public class tw1 extends com.tencent.mm.protobuf.e implements lo3 {
    public tw1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "encash_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "amount", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "biz_type", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "biz_acct_id", 1, false, null), com.tencent.mm.protobuf.j.c(101, "report_session_id", 1, false, null)});
        this.__printBytes = true;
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
