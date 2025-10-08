package wq4;

/* loaded from: classes2.dex */
public class n11 extends com.tencent.mm.protobuf.e implements lo3 {
    public n11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "request_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(5, "lbs_location", 8, false, u71.class, null), com.tencent.mm.protobuf.j.c(6, "keyword", 1, false, null), com.tencent.mm.protobuf.j.c(7, "entry_time", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "is_auto_query", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(10, "material_lbs_location", 8, false, u71.class, null)});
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
