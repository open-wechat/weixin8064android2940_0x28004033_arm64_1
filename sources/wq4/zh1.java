package wq4;

/* loaded from: classes7.dex */
public class zh1 extends com.tencent.mm.protobuf.e implements mo3 {
    public zh1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "lotteryInfo", 8, false, tr1.class, null), com.tencent.mm.protobuf.j.b(3, "errorPage", 8, false, aj1.class, null)});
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
