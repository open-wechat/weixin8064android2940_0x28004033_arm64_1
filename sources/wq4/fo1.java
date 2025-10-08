package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class fo1 extends com.tencent.mm.protobuf.e implements lo3 {
    public fo1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, ConstantsKinda.INTENT_LITEAPP_APPID, 1, false, null), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.b(6, "ext_device_info", 8, false, pi0.class, null), com.tencent.mm.protobuf.j.c(7, "extra_anti_info", 1, false, null), com.tencent.mm.protobuf.j.c(8, "opensdk_version", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "platform_id", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "game_user_id", 1, false, null), com.tencent.mm.protobuf.j.c(11, "only_need_play_together_info", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(12, "dynamic_card_version", 8, false, pi1.class, null), com.tencent.mm.protobuf.j.b(13, "paging_get_dynamic_item", 8, false, ts4.class, null), com.tencent.mm.protobuf.j.b(14, "game_category_info", 8, false, bx2.class, null)});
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
