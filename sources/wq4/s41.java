package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class s41 extends com.tencent.mm.protobuf.e implements lo3 {
    public s41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "product_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "spu_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "product_type", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "product_ext_info", 6, false, null), com.tencent.mm.protobuf.j.c(10, "ec_source", 1, false, null), com.tencent.mm.protobuf.j.c(11, "req_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "product_card_key", 1, false, null)});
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
