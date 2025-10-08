package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x1 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ MMGameWebTabUI f132891a;

    public x1(MMGameWebTabUI mMGameWebTabUI) {
        this.f132891a = mMGameWebTabUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        MMGameWebTabUI mMGameWebTabUI;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (mMGameWebTabUI = this.f132891a) == null || mMGameWebTabUI.isFinishing()) {
            return;
        }
        m2.j("MicroMsg.MMGameWebTabUI", "MMGameWebTabUI exit!", null);
        mMGameWebTabUI.finish();
    }
}
