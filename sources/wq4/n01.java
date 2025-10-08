package wq4;

/* loaded from: classes2.dex */
public class n01 extends com.tencent.mm.protobuf.e implements lo3 {
    public n01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "force_test_env", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(5, "page_buffer", 6, false, null)});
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
