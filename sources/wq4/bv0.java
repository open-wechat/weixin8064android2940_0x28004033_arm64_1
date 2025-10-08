package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class bv0 extends com.tencent.mm.protobuf.e implements lo3 {
    public bv0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "mic_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(5, "mic_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "mic_live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "mic_object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.b(10, "gesture_list", 8, true, rk1.class, null), com.tencent.mm.protobuf.j.c(11, "gesture_sdk_version", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "qrcode_poster_styles_version", 2, false, 0), com.tencent.mm.protobuf.j.c(15, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0)});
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
