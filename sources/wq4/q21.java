package wq4;

/* loaded from: classes2.dex */
public class q21 extends com.tencent.mm.protobuf.e implements mo3 {
    public q21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "total_num", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "total_value", 5, false, Float.valueOf(0.0f)), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "info_list", 8, true, l02.class, null), com.tencent.mm.protobuf.j.c(7, "reward_total_amount_in_wecoin", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "reward_total_amount_in_heat", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "heat_value", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(10, "live_heat_value", 3, false, new Long(0L))});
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
