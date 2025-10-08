package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class w23 extends com.tencent.mm.protobuf.e implements lo3 {
    public w23() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "wevision_sdk_version", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "page_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "enter_type", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "from_tpl_id", 1, false, null), com.tencent.mm.protobuf.j.c(8, "event_topic_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "force_test_env", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(10, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(11, "tab_tips_by_pass_info", 6, false, null), com.tencent.mm.protobuf.j.c(12, "song_id", 1, false, null), com.tencent.mm.protobuf.j.c(13, "enter_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "tab_id", 3, false, new Long(0L))});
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
