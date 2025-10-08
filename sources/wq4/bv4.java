package wq4;

/* loaded from: classes2.dex */
public class bv4 extends com.tencent.mm.protobuf.e implements lo3 {
    public bv4() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "base_request", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "report_type", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "report_link", 6, false, null), com.tencent.mm.protobuf.j.c(4, "aid", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "trace_id", 6, false, null), com.tencent.mm.protobuf.j.c(6, "pos_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, "report_extra_data", 1, false, null), com.tencent.mm.protobuf.j.c(8, "not_display_ad_reason", 2, false, 0)});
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
