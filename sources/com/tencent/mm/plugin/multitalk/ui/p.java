package com.tencent.mm.plugin.multitalk.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.multitalk.model.e3;
import k83.e4;

/* loaded from: classes13.dex */
public class p extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141484a;

    public p(MultiTalkMainUI multiTalkMainUI) {
        this.f141484a = multiTalkMainUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && e3.sa().f141368s == e4.Inviting) {
            e3.sa().X();
            this.f141484a.f141426m = false;
        }
    }
}
