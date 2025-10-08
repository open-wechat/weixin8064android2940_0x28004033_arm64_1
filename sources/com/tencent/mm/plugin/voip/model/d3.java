package com.tencent.mm.plugin.voip.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes13.dex */
public class d3 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e3 f166355a;

    public d3(e3 e3Var) {
        this.f166355a = e3Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((rd5.t0) rd5.t0.f344539d).h(new c3(this), "VoipServiceEx-mBatInfoReceiver");
    }
}
