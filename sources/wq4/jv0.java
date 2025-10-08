package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public class jv0 extends com.tencent.mm.protobuf.e implements lo3 {
    public jv0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "nickname", 1, false, null), com.tencent.mm.protobuf.j.c(3, "headImg", 6, false, null), com.tencent.mm.protobuf.j.c(4, "headImgUrl", 1, false, null), com.tencent.mm.protobuf.j.b(5, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(6, "signature", 1, false, null), com.tencent.mm.protobuf.j.b(7, TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, 8, false, au0.class, null), com.tencent.mm.protobuf.j.c(8, "notShowLocationSwitch", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "notShowSexSwitch", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "registerInfo", 8, false, au0.class, null), com.tencent.mm.protobuf.j.c(11, "showFinderInWx", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "create_info", 8, false, t60.class, null), com.tencent.mm.protobuf.j.c(13, "not_recommend_to_friend", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "clientid", 1, false, null)});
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
