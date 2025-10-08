package wq4;

/* loaded from: classes2.dex */
public class ux0 extends com.tencent.mm.protobuf.e implements mo3 {
    public ux0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.c(1, "url", 1, false, null), com.tencent.mm.protobuf.j.c(2, "thumbUrl", 1, false, null), com.tencent.mm.protobuf.j.c(3, "waitType", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "BaseResponse", 8, false, kd.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(3);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(3, kdVar);
        return this;
    }
}
