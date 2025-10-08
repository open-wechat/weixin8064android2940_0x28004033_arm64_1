package wq4;

/* loaded from: classes2.dex */
public class l11 extends com.tencent.mm.protobuf.e implements lo3 {
    public l11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "anchorFinderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "anchor_export_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(5, "by_pass_session_buffer", 1, false, null), com.tencent.mm.protobuf.j.b(6, "client_status", 8, false, lh1.class, null)});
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
