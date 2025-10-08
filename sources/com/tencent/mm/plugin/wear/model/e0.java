package com.tencent.mm.plugin.wear.model;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final BroadcastReceiver f171385a;

    public e0() {
        d0 d0Var = new d0(this);
        this.f171385a = d0Var;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        a3.f181960a.registerReceiver(d0Var, intentFilter);
    }
}
