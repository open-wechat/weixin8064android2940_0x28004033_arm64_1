package wq4;

/* loaded from: classes2.dex */
public class s81 extends com.tencent.mm.protobuf.e implements lo3 {
    public s81() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.c(1, "anchor_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(2, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "product_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "req_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "BaseRequest", 8, false, jd.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(4);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(4, jdVar);
        return this;
    }
}
