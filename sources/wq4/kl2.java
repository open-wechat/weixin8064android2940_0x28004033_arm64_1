package wq4;

/* loaded from: classes2.dex */
public class kl2 extends com.tencent.mm.protobuf.e implements mo3 {
    public kl2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "type", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "qrcode_generator_version", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "comment_info", 8, false, kt0.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
