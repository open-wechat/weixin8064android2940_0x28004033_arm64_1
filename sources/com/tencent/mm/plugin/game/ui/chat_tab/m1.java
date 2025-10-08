package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class m1 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ GameWebTabUI f132850a;

    public m1(GameWebTabUI gameWebTabUI) {
        this.f132850a = gameWebTabUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        GameWebTabUI gameWebTabUI;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (gameWebTabUI = this.f132850a) == null || gameWebTabUI.isFinishing()) {
            return;
        }
        if (!intent.hasExtra("game_finish_activity_id")) {
            m2.j("MicroMsg.GameWebTabUI", "GameWebTabUI exit!", null);
            gameWebTabUI.finish();
        } else if (System.identityHashCode(gameWebTabUI) == intent.getIntExtra("game_finish_activity_id", -1)) {
            m2.j("MicroMsg.GameWebTabUI", "GameWebTabUI exit from GameTabHelper.finish", null);
            gameWebTabUI.finish();
        }
    }
}
