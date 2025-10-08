package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes2.dex */
public class pg2 extends com.tencent.mm.protobuf.e implements mo3 {
    public pg2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null), com.tencent.mm.protobuf.j.b(4, "poi_group_buy_coupon_list", 8, true, ix4.class, null), com.tencent.mm.protobuf.j.c(5, "last_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(6, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "footer_wording", 1, false, null)});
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
