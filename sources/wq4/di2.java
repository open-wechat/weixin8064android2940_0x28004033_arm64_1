package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class di2 extends com.tencent.mm.protobuf.e implements mo3 {
    public di2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "words", 1, false, null), com.tencent.mm.protobuf.j.c(6, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null)});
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
