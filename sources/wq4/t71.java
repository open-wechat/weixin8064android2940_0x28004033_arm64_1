package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class t71 extends com.tencent.mm.protobuf.e implements mo3 {
    public t71() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.b(6, "layout_info", 8, false, lo2.class, null), com.tencent.mm.protobuf.j.b(7, "jump_live_tab", 8, false, k71.class, null), com.tencent.mm.protobuf.j.c(8, "prefech_min_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "debug_message", 6, false, null), com.tencent.mm.protobuf.j.c(10, "refresh_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "skip_feeds_report", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(12, "style_info", 8, false, d22.class, null), com.tencent.mm.protobuf.j.b(13, "live_card_highlight_tag", 8, false, vg1.class, null), com.tencent.mm.protobuf.j.b(14, "async_load_info_config", 8, false, r22.class, null), com.tencent.mm.protobuf.j.c(15, "live_card_auto_play_flag", 2, false, 0)});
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
