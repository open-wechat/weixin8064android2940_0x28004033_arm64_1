package wq4;

/* loaded from: classes2.dex */
public class p72 extends com.tencent.mm.protobuf.e implements mo3 {
    public p72() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "live_duration_seconds", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "live_audiences_num", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "live_be_liked_num", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "live_new_fans_num", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "max_online_count", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "audiences_avg_seconds", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "biz_live_new_fans_num", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "replay_privilege", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "new_live_be_liked_num", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(11, "replay_switch_status", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "guide_generation_replay", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "generate_replay_page_display_info", 1, false, null), com.tencent.mm.protobuf.j.b(15, "auto_gen_replay_option", 8, false, nf1.class, null)});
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
