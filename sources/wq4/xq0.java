package wq4;

/* loaded from: classes2.dex */
public class xq0 extends com.tencent.mm.protobuf.e implements lo3 {
    public xq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "ids", 8, true, yq0.class, null), com.tencent.mm.protobuf.j.c(4, "batch_load_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "status", 8, false, is0.class, null)});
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
