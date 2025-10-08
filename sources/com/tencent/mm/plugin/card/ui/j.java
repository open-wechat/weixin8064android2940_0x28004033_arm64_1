package com.tencent.mm.plugin.card.ui;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes13.dex */
public class j implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public int f89652d = 0;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        tm1.i iVar;
        if (this.f89652d < 0) {
            if (activity == null || !(activity instanceof CardDetailUI)) {
                rg0.j1.e().j(new i(this));
            } else {
                CardDetailUI cardDetailUI = (CardDetailUI) activity;
                b0 b0Var = cardDetailUI.f89392f;
                if (b0Var != null && (iVar = b0Var.f89566p) != null && (iVar instanceof tm1.r)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcitivityLifecycleListener", "CardAcitivityLifecycleListener on activity from background to foreground\uff01is showing CardDetailUI,updateCodeView!", null);
                    cardDetailUI.f89392f.f89566p.l(um1.e.CARDCODEREFRESHACTION_ENTERFOREGROUND);
                }
            }
        }
        this.f89652d++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f89652d--;
    }
}
