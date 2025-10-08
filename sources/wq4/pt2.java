package wq4;

/* loaded from: classes2.dex */
public class pt2 extends com.tencent.mm.protobuf.e implements lo3 {
    public pt2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(4, "type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "url", 1, false, null), com.tencent.mm.protobuf.j.c(6, "musicSid", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "article_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "cmd_item", 8, false, ms0.class, null), com.tencent.mm.protobuf.j.c(12, "last_buffer", 6, false, null)});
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
