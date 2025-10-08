package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class cm2 extends com.tencent.mm.protobuf.e implements lo3 {
    public cm2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "query", 1, false, null), com.tencent.mm.protobuf.j.c(3, "offset", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "lastBuff", 6, false, null), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "requestId", 1, false, null), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(8, "hotwordSessionBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(9, "topicBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(10, "objHotwordInfoBuff", 6, false, null), com.tencent.mm.protobuf.j.c(13, "ugc_collection_video_buff", 6, false, null)});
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
