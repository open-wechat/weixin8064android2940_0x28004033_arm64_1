package wq4;

/* loaded from: classes2.dex */
public class wu0 extends com.tencent.mm.protobuf.e implements mo3 {
    public wu0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "task_id", 1, false, null), com.tencent.mm.protobuf.j.c(3, "query_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "query_max_times", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "context_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(6, "show_long_wait_button", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "estimated_aigc_wait_time", 2, false, 0)});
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
