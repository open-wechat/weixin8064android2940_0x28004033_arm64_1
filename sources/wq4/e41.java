package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class e41 extends com.tencent.mm.protobuf.e implements mo3 {
    public e41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(3, "words", 1, false, null), com.tencent.mm.protobuf.j.c(4, "cover_url", 1, false, null), com.tencent.mm.protobuf.j.c(5, "post_tips_stream_by_pass", 6, false, null), com.tencent.mm.protobuf.j.c(6, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null), com.tencent.mm.protobuf.j.c(7, "operation_name", 1, false, null), com.tencent.mm.protobuf.j.c(8, "is_preloading", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(9, "music_post_tips_detail", 8, false, nh4.class, null)});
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
