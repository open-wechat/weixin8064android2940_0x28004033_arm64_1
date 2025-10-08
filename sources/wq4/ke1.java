package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class ke1 extends com.tencent.mm.protobuf.e implements lo3 {
    public ke1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.b(4, "msg", 8, false, xa1.class, null), com.tencent.mm.protobuf.j.c(5, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(8, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(9, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(10, "need_sdk_info", 7, false, Boolean.FALSE)});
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
