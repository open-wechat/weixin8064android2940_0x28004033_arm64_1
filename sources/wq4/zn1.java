package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class zn1 extends com.tencent.mm.protobuf.e implements lo3 {
    public zn1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "anchor_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(9, "shop_request_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "stock_id", 1, false, null), com.tencent.mm.protobuf.j.c(11, "pull_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "ux_info", 6, false, null), com.tencent.mm.protobuf.j.c(13, "spu_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(14, "product_type", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "product_ext_info", 6, false, null), com.tencent.mm.protobuf.j.c(16, "ec_source", 1, false, null), com.tencent.mm.protobuf.j.c(100, "last_buffer", 6, false, null)});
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
