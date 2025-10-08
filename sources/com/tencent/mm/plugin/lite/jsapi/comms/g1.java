package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h1 f135046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var) {
        super(1);
        this.f135046d = h1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        h1 h1Var = this.f135046d;
        if (iIntValue == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "setSearchTagResult, uploadEmoji success.", null);
            h1Var.f134947f.c(ph5.b1.d(new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, "ok")));
        } else if (iIntValue == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "onSetSearchTagResult, User confirmed navigation to purchase page", null);
            h1Var.f134947f.c(ph5.b1.d(new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, "ok")));
        } else if (iIntValue != 2) {
            h1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "onSetSearchTagResult, uploadEmoji failed.", null);
            h1Var.f134947f.a(StateEvent.ProcessResult.FAILED);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonSetSearchTagResult", "onSetSearchTagResult, User cancelled navigation to purchase page", null);
            h1Var.f134947f.c(ph5.b1.d(new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, "ok")));
        }
        return oh5.f0.f319900a;
    }
}
