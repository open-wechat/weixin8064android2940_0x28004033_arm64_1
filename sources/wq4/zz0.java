package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public class zz0 extends com.tencent.mm.protobuf.e implements lo3 {
    public zz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "usernameList", 1, true, null), com.tencent.mm.protobuf.j.c(4, "contact_type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(6, "msgContactList", 8, true, eu0.class, null), com.tencent.mm.protobuf.j.b(7, "fansContactList", 8, true, bu0.class, null), com.tencent.mm.protobuf.j.b(8, "commentContactList", 8, true, xt0.class, null), com.tencent.mm.protobuf.j.b(9, "comment_like_contact_list", 8, true, yt0.class, null), com.tencent.mm.protobuf.j.c(10, "enter_type", 2, false, 0), com.tencent.mm.protobuf.j.b(11, "stranger_infos", 8, true, iu0.class, null), com.tencent.mm.protobuf.j.b(12, "favContactList", 8, true, cu0.class, null), com.tencent.mm.protobuf.j.c(13, "wxUsername", 1, false, null), com.tencent.mm.protobuf.j.b(14, "extRelInfo", 8, false, zt0.class, null), com.tencent.mm.protobuf.j.c(16, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0)});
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
