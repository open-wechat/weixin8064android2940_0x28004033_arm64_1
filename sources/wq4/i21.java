package wq4;

/* loaded from: classes2.dex */
public class i21 extends com.tencent.mm.protobuf.e implements mo3 {
    public i21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "items", 8, true, zv2.class, null), com.tencent.mm.protobuf.j.b(3, "live_mic_info", 8, false, ns1.class, null), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "interval_in_second", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "is_invalid", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "description", 1, false, null), com.tencent.mm.protobuf.j.b(9, "live_room_img", 8, false, iz3.class, null), com.tencent.mm.protobuf.j.c(1000, "local_params_request_unique_code", 1, false, null)});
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
