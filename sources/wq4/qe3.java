package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class qe3 extends com.tencent.mm.protobuf.e implements lo3 {
    public qe3() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, gl.d4.COL_ID, 1, false, null), com.tencent.mm.protobuf.j.c(4, "type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "sdk_version", 2, false, 0), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "short_url", 1, false, null), com.tencent.mm.protobuf.j.c(8, "not_use_cache", 2, false, 0)});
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
