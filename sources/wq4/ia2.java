package wq4;

/* loaded from: classes2.dex */
public class ia2 extends com.tencent.mm.protobuf.e implements lo3 {
    public ia2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "optype", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "objectId", 3, true, new Long(0L)), com.tencent.mm.protobuf.j.b(5, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(6, "modmentionedInfo", 8, true, hd4.class, null)});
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
