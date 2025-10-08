package wq4;

/* loaded from: classes7.dex */
public class th2 extends com.tencent.mm.protobuf.e implements lo3 {
    public th2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveCookies", 6, false, null), com.tencent.mm.protobuf.j.b(4, "msg", 8, false, ku1.class, null), com.tencent.mm.protobuf.j.c(5, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "clientMsgId", 1, false, null), com.tencent.mm.protobuf.j.c(7, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(10, "report_info", 8, false, sh2.class, null), com.tencent.mm.protobuf.j.b(11, "live_report_base_info", 8, false, a02.class, null)});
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
