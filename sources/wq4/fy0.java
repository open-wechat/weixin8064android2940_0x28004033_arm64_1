package wq4;

/* loaded from: classes2.dex */
public class fy0 extends com.tencent.mm.protobuf.e implements lo3 {
    public fy0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "postUsername", 1, false, null), com.tencent.mm.protobuf.j.c(3, "opType", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "refObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(6, "refObjectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(8, "sessionBuffer", 1, false, null), com.tencent.mm.protobuf.j.c(9, "enterType", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(11, "follow_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "ref_live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(13, "reserve_inner_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "from_mention_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(15, "ux_info", 6, false, null), com.tencent.mm.protobuf.j.c(16, "enhance_follow_btn", 2, false, 0), com.tencent.mm.protobuf.j.b(17, "newlife_report_info", 8, false, cy0.class, null)});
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
