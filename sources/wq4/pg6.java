package wq4;

/* loaded from: classes2.dex */
public class pg6 extends com.tencent.mm.protobuf.e implements mo3 {
    public pg6() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "StartPos", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "TotalLen", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "ClientId", 1, false, null), com.tencent.mm.protobuf.j.c(5, "CardImgUrl", 1, false, null)});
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
