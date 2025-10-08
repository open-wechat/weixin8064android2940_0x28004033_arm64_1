package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f5 implements i40.x {

    /* renamed from: a */
    public final /* synthetic */ g5 f135040a;

    public f5(g5 g5Var) {
        this.f135040a = g5Var;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.d(intent);
        g5 g5Var = this.f135040a;
        if (i16 != 4132) {
            g5Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShareMediaToTimeline", "onSnsActivityResult receive other code(not 4132): " + i17, null);
            return;
        }
        if (i17 == -1) {
            g5Var.f134947f.d(new JSONObject().put(TPReportKeys.PlayerStep.PLAYER_REASON, "ok"), false);
            return;
        }
        if (i17 == 0) {
            g5Var.f134947f.d(new JSONObject().put(TPReportKeys.PlayerStep.PLAYER_REASON, "canceled"), false);
            return;
        }
        g5Var.f134947f.a("activity result is invalid, result code: " + i17);
    }
}
