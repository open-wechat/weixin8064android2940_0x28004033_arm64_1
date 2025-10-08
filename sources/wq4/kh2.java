package wq4;

/* loaded from: classes2.dex */
public class kh2 extends com.tencent.mm.protobuf.e implements lo3 {
    public kh2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(4, "clientid", 1, false, null), com.tencent.mm.protobuf.j.b(5, "trace_info", 8, false, ei2.class, null), com.tencent.mm.protobuf.j.c(6, "post_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "post_scene", 2, false, 0)});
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
