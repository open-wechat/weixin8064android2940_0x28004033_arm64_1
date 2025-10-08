package wq4;

/* loaded from: classes2.dex */
public class kz0 extends com.tencent.mm.protobuf.e implements mo3 {
    public kz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contactList", 8, true, gx0.class, null), com.tencent.mm.protobuf.j.c(3, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "lastBuff", 6, false, null)});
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
