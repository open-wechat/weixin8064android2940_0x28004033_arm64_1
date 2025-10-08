package wq4;

/* loaded from: classes2.dex */
public class l01 extends com.tencent.mm.protobuf.e implements lo3 {
    public l01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "tabType", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(7, "topicId", 3, false, new Long(0L))});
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
