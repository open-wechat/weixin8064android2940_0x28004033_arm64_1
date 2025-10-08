package wq4;

/* loaded from: classes2.dex */
public class mx0 extends com.tencent.mm.protobuf.e implements lo3 {
    public mx0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "template_id", 1, false, null), com.tencent.mm.protobuf.j.c(5, "timestamp_ms", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "from_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "session_buffer", 1, false, null)});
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
