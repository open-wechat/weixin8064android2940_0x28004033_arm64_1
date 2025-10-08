package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class js0 extends com.tencent.mm.protobuf.e implements lo3 {
    public js0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "objcetNonceId", 1, false, null), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0)});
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
