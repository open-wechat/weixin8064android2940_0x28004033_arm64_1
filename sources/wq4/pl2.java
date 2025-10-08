package wq4;

/* loaded from: classes2.dex */
public class pl2 extends com.tencent.mm.protobuf.e implements mo3 {
    public pl2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "lastBuff", 6, false, null), com.tencent.mm.protobuf.j.b(4, "fansContactList", 8, true, gx0.class, null)});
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
