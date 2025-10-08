package wq4;

/* loaded from: classes2.dex */
public class c62 extends com.tencent.mm.protobuf.e implements mo3 {
    public c62() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "isVerified", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(3, "realnameUrl", 1, false, null), com.tencent.mm.protobuf.j.c(4, "ticket", 6, false, null)});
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
