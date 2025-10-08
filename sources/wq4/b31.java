package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class b31 extends com.tencent.mm.protobuf.e implements lo3 {
    public b31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "mentionType", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "lastBuf", 6, false, null), com.tencent.mm.protobuf.j.c(4, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.b(6, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(7, "requestScene", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "aggregated_root_mention_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(10, "wx_username", 1, false, null), com.tencent.mm.protobuf.j.c(20, "fetch_mode", 2, false, 0), com.tencent.mm.protobuf.j.c(21, "page_buffer", 6, false, null)});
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
