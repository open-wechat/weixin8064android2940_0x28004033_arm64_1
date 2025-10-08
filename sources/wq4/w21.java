package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes2.dex */
public class w21 extends com.tencent.mm.protobuf.e implements mo3 {
    public w21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "tab_list", 8, true, i52.class, null), com.tencent.mm.protobuf.j.b(3, "lbs_info", 8, false, dr1.class, null), com.tencent.mm.protobuf.j.c(4, "prefech_min_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "prefech_tab_pull_type", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "prefech_pre_tab_pull_type", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "prefech_next_tab_pull_type", 2, false, 0), com.tencent.mm.protobuf.j.c(8, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null), com.tencent.mm.protobuf.j.c(9, "hide_tabs", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "nav_tab_list", 8, true, i52.class, null)});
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
