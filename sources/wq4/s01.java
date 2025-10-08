package wq4;

/* loaded from: classes2.dex */
public class s01 extends com.tencent.mm.protobuf.e implements mo3 {
    public s01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "help_promotion_infos", 8, true, t51.class, null), com.tencent.mm.protobuf.j.c(3, "last_buff", 1, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(5, "total_count", 2, false, 0)});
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
