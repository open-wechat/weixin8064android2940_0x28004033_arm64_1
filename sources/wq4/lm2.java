package wq4;

/* loaded from: classes7.dex */
public class lm2 extends com.tencent.mm.protobuf.e implements lo3 {
    public lm2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "anchorStatusBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(7, "liveStatus", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "anchor_status_op_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(10, "anchor_setting_op_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(11, "start_report_info", 8, false, bo2.class, null), com.tencent.mm.protobuf.j.c(12, "create_live_bubble_buffer", 6, false, null)});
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
