package wq4;

/* loaded from: classes2.dex */
public class kx0 extends com.tencent.mm.protobuf.e implements lo3 {
    public kx0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "optype", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.c(6, "favId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(8, "sessionBuffer", 1, false, null), com.tencent.mm.protobuf.j.c(9, "source_type", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "newlife_report_info", 8, false, jx0.class, null)});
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
