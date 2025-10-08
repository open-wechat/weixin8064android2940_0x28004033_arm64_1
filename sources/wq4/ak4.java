package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class ak4 extends com.tencent.mm.protobuf.e implements mo3 {
    public ak4() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "newlife_tab_list", 8, true, ck4.class, null), com.tencent.mm.protobuf.j.b(7, "prefetch_conf", 8, false, tj4.class, null), com.tencent.mm.protobuf.j.c(9, "debug_message", 1, false, null), com.tencent.mm.protobuf.j.b(10, "search_result", 8, false, yj4.class, null), com.tencent.mm.protobuf.j.b(11, "top_bar_post_guide", 8, false, pj4.class, null), com.tencent.mm.protobuf.j.b(12, "post_education_page", 8, false, oj4.class, null), com.tencent.mm.protobuf.j.c(13, "stream_show_type", 2, false, 0), com.tencent.mm.protobuf.j.b(14, "tag_folded_stream", 8, false, ek4.class, null), com.tencent.mm.protobuf.j.b(15, "tag_relateded_stream", 8, false, fk4.class, null), com.tencent.mm.protobuf.j.b(16, "user_tag_stream", 8, false, hk4.class, null)});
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
