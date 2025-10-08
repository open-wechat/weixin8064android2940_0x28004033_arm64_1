package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class j01 extends com.tencent.mm.protobuf.e implements lo3 {
    public j01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(3, "lastId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "lastBuff", 6, false, null), com.tencent.mm.protobuf.j.b(5, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(6, "onlyDuringLiveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0)});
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
