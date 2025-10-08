package wq4;

/* loaded from: classes2.dex */
public class ql1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ql1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(3, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "member_count", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "members", 8, true, pj1.class, null), com.tencent.mm.protobuf.j.b(6, "audience_member", 8, false, pj1.class, null), com.tencent.mm.protobuf.j.c(7, "intimacy_distance_to_prev_member", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "super_fans_count", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "audience_current_rank", 2, false, 0)});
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
