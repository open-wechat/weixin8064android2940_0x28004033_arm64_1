package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class y3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68671d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(LaunchAAUI launchAAUI) {
        super(false);
        this.f68671d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        LaunchAAUI launchAAUI = this.f68671d;
        launchAAUI.hideTenpayKB();
        launchAAUI.hideVKB();
        LaunchAAUI.X6(launchAAUI, 233, launchAAUI.H);
    }
}
