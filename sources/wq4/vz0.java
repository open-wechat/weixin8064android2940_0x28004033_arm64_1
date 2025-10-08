package wq4;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class vz0 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public vz0() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "maxCommentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "needObject", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(6, "rootCommentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(8, "refCommentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(10, TencentLocation.EXTRA_DIRECTION, 2, false, 0), com.tencent.mm.protobuf.j.c(11, "encryptedObjectid", 1, false, null), com.tencent.mm.protobuf.j.c(12, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(13, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(14, "identityScene", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "pullScene", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "likeBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(17, "platform_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(18, "need_selection", 2, false, 0), com.tencent.mm.protobuf.j.c(19, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(20, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.b(21, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.b(22, "vertifyInfo", 8, false, dw1.class, null), com.tencent.mm.protobuf.j.c(23, "trace_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(24, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(25, "share_time", 2, false, 0), com.tencent.mm.protobuf.j.b(29, "tab_tips_info", 8, false, s26.class, null), com.tencent.mm.protobuf.j.c(31, "request_scene", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(34, "share_user_info", 8, false, xm2.class, null), com.tencent.mm.protobuf.j.c(35, "related_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(36, "from_session_id", 1, false, null)});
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
