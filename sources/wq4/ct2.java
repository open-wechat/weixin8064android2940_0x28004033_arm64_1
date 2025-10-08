package wq4;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class ct2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ct2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(3, "maxId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "firstPageMD5", 1, false, null), com.tencent.mm.protobuf.j.c(5, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(6, "need_fans_count", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(8, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(9, "enterType", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(11, "topicId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "tabType", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(14, "biz_username", 1, false, null), com.tencent.mm.protobuf.j.c(15, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(16, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(17, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(18, "ref_live_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(19, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(20, "live_notice_id", 1, false, null), com.tencent.mm.protobuf.j.c(21, "from_collection_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(22, "from_new_tab", 2, false, 0), com.tencent.mm.protobuf.j.b(25, "preload", 8, false, bt2.class, null), com.tencent.mm.protobuf.j.c(26, "opensdk_appid", 1, false, null), com.tencent.mm.protobuf.j.c(27, TencentLocation.EXTRA_DIRECTION, 2, false, 0), com.tencent.mm.protobuf.j.c(28, "up_lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(29, "flag", 3, false, new Long(0L))});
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
