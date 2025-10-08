package wq4;

/* loaded from: classes2.dex */
public class ff1 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ff1() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "need_purchase", 7, false, bool), com.tencent.mm.protobuf.j.c(3, "bill_no", 1, false, null), com.tencent.mm.protobuf.j.c(4, "resp_buff", 6, false, null), com.tencent.mm.protobuf.j.c(5, "already_super_fans", 7, false, bool)});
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
