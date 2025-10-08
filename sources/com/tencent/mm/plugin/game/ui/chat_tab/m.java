package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class m extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ o f132849a;

    public m(o oVar) {
        this.f132849a = oVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o oVar;
        MMActivity mMActivity;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (mMActivity = (oVar = this.f132849a).f132853a) == null || mMActivity.isFinishing()) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "gamecenter exit!", null);
        oVar.f132853a.finish();
    }
}
