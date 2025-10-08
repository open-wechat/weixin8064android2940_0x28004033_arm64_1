package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class rl2 extends com.tencent.mm.protobuf.e implements lo3 {
    public rl2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(4, "hotwordLastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "hotwordSessionBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(6, "objHotwordInfoBuff", 6, false, null), com.tencent.mm.protobuf.j.c(7, "limit", 2, false, 0)});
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
