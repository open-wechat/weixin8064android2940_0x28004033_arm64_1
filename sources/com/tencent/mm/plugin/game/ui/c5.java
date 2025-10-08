package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class c5 extends e {
    public c5(Context context, int i16) {
        super(context, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
        this.f132929e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getTag() instanceof com.tencent.mm.plugin.game.model.e1) {
            com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) view.getTag();
            int i16 = e1Var.field_msgType;
            Context context = this.f132928d;
            if (i16 == 6) {
                if (x8.K0(e1Var.T1)) {
                    return;
                }
                com.tencent.mm.game.report.l.d(this.f132928d, 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 5, aw2.f.v(context, e1Var.T1, null, null), 0, e1Var.field_appId, this.f132929e, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.a(null, null, e1Var.N2, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putCharSequence("game_app_id", e1Var.field_appId);
            bundle.putInt("game_report_from_scene", com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
            com.tencent.mm.game.report.l.d(this.f132928d, 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 5, aw2.f.o(context, e1Var.field_appId, null, bundle, 0), 0, e1Var.field_appId, this.f132929e, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, com.tencent.mm.game.report.l.a(null, null, e1Var.N2, null));
        }
    }
}
