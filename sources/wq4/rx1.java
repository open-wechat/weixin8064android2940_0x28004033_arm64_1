package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class rx1 extends com.tencent.mm.protobuf.e implements lo3 {
    public rx1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "productId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "promote_type", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "ad_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(11, "spu_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "product_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "product_ext_info", 6, false, null), com.tencent.mm.protobuf.j.c(15, "promoting_business_type", 2, false, 0), com.tencent.mm.protobuf.j.b(16, "item", 8, false, is5.class, null)});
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
