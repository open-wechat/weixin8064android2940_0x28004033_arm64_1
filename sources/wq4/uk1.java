package wq4;

/* loaded from: classes2.dex */
public class uk1 extends com.tencent.mm.protobuf.e implements mo3 {
    public uk1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "has_more", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(3, "thumb_list", 8, true, cd5.class, null), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "low_bitrate_replay_url", 1, false, null), com.tencent.mm.protobuf.j.c(6, "resolution_once_changed", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "resolution_node_list", 8, true, kf5.class, null)});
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
