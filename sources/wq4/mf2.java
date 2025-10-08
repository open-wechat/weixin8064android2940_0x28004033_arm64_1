package wq4;

/* loaded from: classes2.dex */
public class mf2 extends com.tencent.mm.protobuf.e implements lo3 {
    public mf2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.b(3, "cmdList", 8, true, ms0.class, null), com.tencent.mm.protobuf.j.b(4, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(5, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(6, "op_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "op_username", 1, false, null)});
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
