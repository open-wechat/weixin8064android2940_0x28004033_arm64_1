package wq4;

/* loaded from: classes2.dex */
public class zu0 extends com.tencent.mm.protobuf.e implements lo3 {
    public zu0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.b(4, "liveNoticeInfo", 8, false, rv1.class, null), com.tencent.mm.protobuf.j.c(5, "optype", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "platform_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "attach_info", 8, true, oa.class, null), com.tencent.mm.protobuf.j.b(8, "payment_setting", 8, false, cw1.class, null), com.tencent.mm.protobuf.j.c(9, "del_reason", 1, false, null), com.tencent.mm.protobuf.j.c(10, "notice_aggregate_type", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "source_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "modify_reason", 1, false, null), com.tencent.mm.protobuf.j.c(13, "modify_field_flag", 3, false, new Long(0L))});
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
