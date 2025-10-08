package wq4;

/* loaded from: classes2.dex */
public class j21 extends com.tencent.mm.protobuf.e implements lo3 {
    public j21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "notice_id", 1, false, null), com.tencent.mm.protobuf.j.b(3, "verify_info", 8, false, dw1.class, null), com.tencent.mm.protobuf.j.c(4, "anchor_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(5, "last_notice_start_time", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "order", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "notice_aggregate_type", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "notice_aggregate_type_list", 2, true, 0), com.tencent.mm.protobuf.j.c(9, "request_scene", 2, false, 0)});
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
