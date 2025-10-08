package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class ag1 extends com.tencent.mm.protobuf.e implements lo3 {
    public ag1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "song_id_list", 2, true, 0), com.tencent.mm.protobuf.j.c(5, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(7, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(9, "brief_music_infos", 8, true, lg1.class, null)});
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
