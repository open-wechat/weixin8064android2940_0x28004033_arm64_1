package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public class fq2 extends com.tencent.mm.protobuf.e implements lo3 {
    public fq2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "selector", 2, false, 0), com.tencent.mm.protobuf.j.b(3, "keyBuf", 8, false, nh5.class, null), com.tencent.mm.protobuf.j.b(4, "contacts", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.b(5, "self", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.c(6, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(8, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.b(9, "ctrlInfoList", 8, true, lk2.class, null), com.tencent.mm.protobuf.j.c(10, "entranceTipsId", 1, false, null), com.tencent.mm.protobuf.j.b(11, "nearby_ctrl_info_list", 8, true, lk2.class, null), com.tencent.mm.protobuf.j.c(12, "nearby_entrance_tips_id", 1, false, null), com.tencent.mm.protobuf.j.c(13, "stay_display_tab_type", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "clientAiInfo", 1, false, null), com.tencent.mm.protobuf.j.c(15, "fredDeleted", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "freqctrlSet", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(17, "clientInfo", 8, false, qp2.class, null), com.tencent.mm.protobuf.j.b(18, "clientStatus", 8, false, rp2.class, null), com.tencent.mm.protobuf.j.c(19, "multi_finder_username", 1, true, null), com.tencent.mm.protobuf.j.b(20, "coordinate", 8, false, lu0.class, null), com.tencent.mm.protobuf.j.b(21, "entrance_expose_content", 8, false, fh0.class, null), com.tencent.mm.protobuf.j.c(22, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(23, "sync_club_info_list", 8, true, sp2.class, null), com.tencent.mm.protobuf.j.b(24, "sns_ctrl_info_list", 8, true, lk2.class, null), com.tencent.mm.protobuf.j.b(25, "reddot_expose_infos", 8, true, ok2.class, null)});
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
