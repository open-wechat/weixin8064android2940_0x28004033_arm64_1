package com.tencent.mm.ui;

import android.os.Message;

/* loaded from: classes7.dex */
public class t8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ LauncherUITabView f196671a;

    public t8(LauncherUITabView launcherUITabView) {
        this.f196671a = launcherUITabView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f196671a.f185276i.onTabClick(0);
    }
}
