package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class s22 extends com.tencent.mm.protobuf.e implements lo3 {
    public s22() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "object_uid_list", 8, true, ef2.class, null), com.tencent.mm.protobuf.j.c(4, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(5, "live_report_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "comment_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(8, "client_user_agent", 1, false, null), com.tencent.mm.protobuf.j.c(9, "uxinfo", 1, false, null), com.tencent.mm.protobuf.j.c(10, "scenes", 2, true, 0), com.tencent.mm.protobuf.j.c(11, "is_refresh", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(12, "trigger_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "user_location", 8, false, c04.class, null), com.tencent.mm.protobuf.j.c(14, "live_aggregation_card_id", 1, true, null), com.tencent.mm.protobuf.j.b(15, "card_info_list", 8, true, or.class, null), com.tencent.mm.protobuf.j.b(16, "liveroom_info", 8, true, jz3.class, null)});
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
