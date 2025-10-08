package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class ws4 extends com.tencent.mm.protobuf.e {
    public ws4() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.c(1, "pairing_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(2, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null), com.tencent.mm.protobuf.j.c(3, "sub_title", 1, false, null), com.tencent.mm.protobuf.j.b(4, "title_jump_info", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(5, "img_list", 8, true, vs4.class, null), com.tencent.mm.protobuf.j.b(6, "product_list", 8, true, ys4.class, null)});
        this.__printBytes = true;
    }
}
