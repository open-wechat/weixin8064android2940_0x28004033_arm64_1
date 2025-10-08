package wq4;

/* loaded from: classes2.dex */
public class g11 extends com.tencent.mm.protobuf.e implements mo3 {
    public g11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "live_info", 8, true, x51.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "start_time_range", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "end_time_range", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "total_count", 2, false, 0)});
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
