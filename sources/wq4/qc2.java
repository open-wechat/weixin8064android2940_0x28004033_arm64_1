package wq4;

/* loaded from: classes2.dex */
public class qc2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public qc2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "func_msg_report_ext_info", 1, false, null), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(6, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(7, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(9, "notice_type", 2, false, 0)});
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
