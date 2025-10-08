package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class b81 extends com.tencent.mm.protobuf.e implements lo3 {
    public b81() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "count", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, TPReportKeys.Common.COMMON_SEQ, 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "live_msg_type", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "client_msg_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(11, "optype", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(13, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(14, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(16, oa.b.SOURCE, 2, false, 0), com.tencent.mm.protobuf.j.c(17, "accumulate_like_count", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(18, "session_buffer", 1, false, null)});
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
