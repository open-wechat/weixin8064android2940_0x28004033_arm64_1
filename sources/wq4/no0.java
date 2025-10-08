package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class no0 extends com.tencent.mm.protobuf.e implements lo3 {
    public no0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(4, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(9, "live_mic_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "mic_type", 2, false, 0), com.tencent.mm.protobuf.j.b(11, "mic_info_list", 8, true, ma4.class, null), com.tencent.mm.protobuf.j.b(12, "self_audience_mic_info_list", 8, true, ma4.class, null), com.tencent.mm.protobuf.j.b(13, "other_live_mic_info_list", 8, true, lz3.class, null), com.tencent.mm.protobuf.j.b(14, "unrecognized_audience_mic_info_list", 8, true, ma4.class, null), com.tencent.mm.protobuf.j.c(15, "report_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "client_timestamp_ms", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(17, "self_anchor_mic_info", 8, false, ma4.class, null)});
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
