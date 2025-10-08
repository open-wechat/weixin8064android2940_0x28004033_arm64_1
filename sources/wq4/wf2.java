package wq4;

/* loaded from: classes2.dex */
public class wf2 extends com.tencent.mm.protobuf.e implements lo3 {
    public wf2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(3, "refObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(5, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(6, "refObjectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null)});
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
