package wq4;

/* loaded from: classes7.dex */
public class j31 extends com.tencent.mm.protobuf.e implements lo3 {
    public j31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "reqList", 8, true, wa2.class, null), com.tencent.mm.protobuf.j.c(4, "support_alias", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(5, "finder_username", 1, false, null)});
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
