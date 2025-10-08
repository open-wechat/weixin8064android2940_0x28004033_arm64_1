package wq4;

/* loaded from: classes2.dex */
public class ac2 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ac2() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "container_list", 8, true, p22.class, null), com.tencent.mm.protobuf.j.b(3, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.c(4, "prefech_min_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "debug_message", 6, false, null), com.tencent.mm.protobuf.j.c(6, "refresh_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(8, "skip_get_all_live_tabs", 7, false, bool), com.tencent.mm.protobuf.j.c(9, "skip_async_load_live_info", 7, false, bool), com.tencent.mm.protobuf.j.c(11, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "skip_feeds_report", 7, false, bool), com.tencent.mm.protobuf.j.c(13, "flags", 2, false, 0), com.tencent.mm.protobuf.j.b(14, "style_info", 8, false, d22.class, null), com.tencent.mm.protobuf.j.b(15, "async_load_info_config", 8, false, r22.class, null), com.tencent.mm.protobuf.j.b(16, "live_discover_preload_config", 8, false, li1.class, null), com.tencent.mm.protobuf.j.c(17, "live_card_auto_play_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(18, "preload_control_config", 8, false, yb2.class, null), com.tencent.mm.protobuf.j.b(19, "quit_live_guide_page_preload_config", 8, false, sj2.class, null), com.tencent.mm.protobuf.j.b(20, "no_reddot_preload_config", 8, false, li1.class, null), com.tencent.mm.protobuf.j.b(21, "jump_nav_prefetch_control", 8, false, w22.class, null), com.tencent.mm.protobuf.j.c(22, "more_live_objects_buffer", 6, false, null)});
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
