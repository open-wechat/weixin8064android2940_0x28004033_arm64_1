package wq4;

/* loaded from: classes2.dex */
public class tj2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public tj2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(5, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(6, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(7, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(8, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.b(9, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.b(10, "live_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.b(11, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(12, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "last_buffer", 6, false, null)});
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
