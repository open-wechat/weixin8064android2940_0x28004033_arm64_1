package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class xk1 extends com.tencent.mm.protobuf.e implements lo3 {
    public xk1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, TPDownloadProxyEnum.USER_DEVICE_ID, 1, false, null), com.tencent.mm.protobuf.j.c(5, "ticket", 1, false, null), com.tencent.mm.protobuf.j.c(6, ConstantsKinda.INTENT_LITEAPP_APPID, 1, false, null), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "platform_id", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "game_user_id", 1, false, null)});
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
