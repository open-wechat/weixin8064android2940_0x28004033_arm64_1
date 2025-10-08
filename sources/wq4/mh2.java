package wq4;

import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class mh2 extends com.tencent.mm.protobuf.e implements lo3 {
    public mh2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.b(4, "object_desc", 8, false, FinderObjectDesc.class, null), com.tencent.mm.protobuf.j.c(5, "object_type", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "client_draft_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(9, "attachment_list", 8, false, tp0.class, null), com.tencent.mm.protobuf.j.c(10, "handle_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "postFlag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "sdk_media_feature", 6, false, null), com.tencent.mm.protobuf.j.c(14, "finder_secret_data", 6, false, null)});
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
