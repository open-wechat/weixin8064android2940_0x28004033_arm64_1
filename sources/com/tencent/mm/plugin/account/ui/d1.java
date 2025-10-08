package com.tencent.mm.plugin.account.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class d1 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomTabActivity f69467a;

    public d1(CustomTabActivity customTabActivity) {
        this.f69467a = customTabActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intent intent2 = new Intent(com.tencent.mm.ui.mmfb.sdk.l.f196068l);
        String str = com.tencent.mm.ui.mmfb.sdk.l.f196062f;
        CustomTabActivity customTabActivity = this.f69467a;
        intent2.putExtra(str, customTabActivity.getIntent().getDataString());
        u4.d.a(customTabActivity).c(intent2);
        customTabActivity.finish();
    }
}
