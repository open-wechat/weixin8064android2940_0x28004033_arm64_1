package wq4;

/* loaded from: classes2.dex */
public class xo0 extends com.tencent.mm.protobuf.e implements lo3 {
    public xo0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "reason_id_list", 2, true, 0), com.tencent.mm.protobuf.j.c(4, "report_data", 1, false, null), com.tencent.mm.protobuf.j.c(5, "report_byp_data", 1, false, null), com.tencent.mm.protobuf.j.c(6, "type", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "business_type", 2, false, 0)});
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
