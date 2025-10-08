package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes3.dex */
public class f implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143808a;

    public f(OfflineAlertView offlineAlertView) {
        this.f143808a = offlineAlertView;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f143808a.getContext(), "http://weixin.qq.com/cgi-bin/readtemplate?t=weixin_small_pay", false);
    }
}
