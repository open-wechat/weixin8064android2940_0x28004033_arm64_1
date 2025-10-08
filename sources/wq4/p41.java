package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class p41 extends com.tencent.mm.protobuf.e implements mo3 {
    public p41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "streamLastBuffer", 6, false, null), com.tencent.mm.protobuf.j.b(6, "preloadInfo", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.c(7, "relatedStreamWording", 1, false, null), com.tencent.mm.protobuf.j.b(8, "card", 8, true, go2.class, null), com.tencent.mm.protobuf.j.b(9, "txt_card", 8, true, ap2.class, null), com.tencent.mm.protobuf.j.b(10, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.b(11, "layout_info", 8, false, lo2.class, null), com.tencent.mm.protobuf.j.b(12, "bar_info", 8, false, pq0.class, null), com.tencent.mm.protobuf.j.c(13, "brief_card_next_wording", 1, false, null), com.tencent.mm.protobuf.j.b(14, "long_video_info", 8, false, no2.class, null), com.tencent.mm.protobuf.j.b(15, "prefetch_config", 8, false, kd3.class, null), com.tencent.mm.protobuf.j.c(16, "from_session_id", 1, false, null), com.tencent.mm.protobuf.j.c(17, "debug_message", 6, false, null), com.tencent.mm.protobuf.j.b(18, "related_recommend_tips", 8, false, vk2.class, null), com.tencent.mm.protobuf.j.b(19, "jump_object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(20, "async_load_info_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(50, "stream_ext_context", 8, false, r26.class, null)});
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
