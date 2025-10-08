package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class e81 extends com.tencent.mm.protobuf.e implements lo3 {
    public e81() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "commentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "opType", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "likeId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "curLikeCount", 2, false, 0), com.tencent.mm.protobuf.j.c(7, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(8, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(9, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(10, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(11, "sessionBuffer", 1, false, null), com.tencent.mm.protobuf.j.c(12, "likeUsername", 1, false, null), com.tencent.mm.protobuf.j.c(13, "isPrivate", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "visibilityMode", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "visibilityLabelIdList", 2, true, 0), com.tencent.mm.protobuf.j.c(16, "sourceType", 2, false, 0), com.tencent.mm.protobuf.j.c(17, "export_id", 1, false, null), com.tencent.mm.protobuf.j.c(18, "platform_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(19, "newlife_report_info", 8, false, d81.class, null), com.tencent.mm.protobuf.j.c(100, "bypass_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(101, "bypass_buffer_type", 2, false, 0)});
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
