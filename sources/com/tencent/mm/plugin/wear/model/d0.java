package com.tencent.mm.plugin.wear.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes10.dex */
public class d0 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ e0 f171383a;

    public d0(e0 e0Var) {
        this.f171383a = e0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.hasExtra("state") && intent.getIntExtra("state", 2) == 0) {
            this.f171383a.getClass();
        }
    }
}
