package wq4;

/* loaded from: classes7.dex */
public class s02 extends com.tencent.mm.protobuf.e implements mo3 {
    public s02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "bill_no", 1, false, null), com.tencent.mm.protobuf.j.c(3, "resp_buff", 6, false, null), com.tencent.mm.protobuf.j.b(4, "error_page", 8, false, aj1.class, null), com.tencent.mm.protobuf.j.b(5, "random_ctx", 8, false, uo1.class, null), com.tencent.mm.protobuf.j.b(6, "attack_ctx", 8, false, lo1.class, null), com.tencent.mm.protobuf.j.b(7, "extra_ctx", 8, false, iw1.class, null)});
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
