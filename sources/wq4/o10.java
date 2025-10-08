package wq4;

/* loaded from: classes2.dex */
public class o10 extends com.tencent.mm.protobuf.e implements lo3 {
    public o10() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "scene_code", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "op_code", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "upload_size", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "download_size", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "concurrent_num", 2, false, 0)});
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
