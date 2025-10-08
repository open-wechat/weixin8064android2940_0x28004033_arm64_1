package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class o02 extends com.tencent.mm.protobuf.e implements lo3 {
    public o02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "reward_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "income_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(5, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "reward_product_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "reward_product_count", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "reward_amount_in_wecoin", 2, false, 0), com.tencent.mm.protobuf.j.c(11, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(12, "prepare_reward_product_count", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "scene_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "business_buff", 6, false, null)});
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
