package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132928d;

    /* renamed from: e, reason: collision with root package name */
    public int f132929e;

    public e(Context context, int i16) {
        this.f132928d = context;
        if (context == null) {
            throw new IllegalArgumentException("context is null.");
        }
    }

    public int a(Context context, com.tencent.mm.plugin.game.model.e1 e1Var) {
        if (e1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageOnClickListener", "game message is null.", null);
            return 0;
        }
        if (!x8.K0(e1Var.field_appId)) {
            Bundle bundle = new Bundle();
            bundle.putCharSequence("game_app_id", e1Var.field_appId);
            bundle.putInt("game_report_from_scene", com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
            return aw2.f.o(context, e1Var.field_appId, null, bundle, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageOnClickListener", "message type : " + e1Var.field_msgType + " ,message.field_appId is null.", null);
        return 0;
    }
}
