package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class ur0 extends com.tencent.mm.protobuf.e implements lo3 {
    public ur0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(4, "tab_type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "ext_buff", 6, false, null), com.tencent.mm.protobuf.j.c(7, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(8, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "finder_username", 1, false, null)});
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
