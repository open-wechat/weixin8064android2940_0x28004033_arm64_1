package wq4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class v21 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public v21() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(4, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "by_pass", 1, false, null), com.tencent.mm.protobuf.j.c(7, FFmpegMetadataRetriever.METADATA_KEY_TITLE, 1, false, null), com.tencent.mm.protobuf.j.c(8, "encrypted_object_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "object_nonce_id", 1, false, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
