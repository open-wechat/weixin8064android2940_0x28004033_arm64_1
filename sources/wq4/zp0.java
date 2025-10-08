package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class zp0 extends com.tencent.mm.protobuf.e implements lo3 {
    public zp0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "anchorFinderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(3, "noticeId", 1, false, null), com.tencent.mm.protobuf.j.c(4, "opType", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "ref_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(6, "verify_info", 8, false, dw1.class, null), com.tencent.mm.protobuf.j.c(7, "promoter_token", 1, false, null), com.tencent.mm.protobuf.j.c(8, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(9, "user_page_enter_type", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(11, "client_info", 1, false, null), com.tencent.mm.protobuf.j.c(12, "notice_aggregate_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "qrcode_url", 1, false, null), com.tencent.mm.protobuf.j.c(14, "notice_aggregate_type_list", 2, true, 0), com.tencent.mm.protobuf.j.c(15, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(16, "my_finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(17, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(18, "gmsg_id", 1, false, null)});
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
