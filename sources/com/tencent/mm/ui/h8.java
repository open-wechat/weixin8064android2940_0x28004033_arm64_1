package com.tencent.mm.ui;

import android.os.Message;

/* loaded from: classes7.dex */
public class h8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LauncherUIBottomTabView f195629a;

    public h8(LauncherUIBottomTabView launcherUIBottomTabView) {
        this.f195629a = launcherUIBottomTabView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f195629a.f185251e.onTabClick(0);
    }
}
