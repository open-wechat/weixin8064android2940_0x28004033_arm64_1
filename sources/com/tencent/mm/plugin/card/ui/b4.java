package com.tencent.mm.plugin.card.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes4.dex */
public class b4 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f89581a;

    public b4(CardShopUI cardShopUI) {
        this.f89581a = cardShopUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("android.intent.action.LOCALE_CHANGED")) {
            return;
        }
        int i16 = CardShopUI.f89524t;
        CardShopUI cardShopUI = this.f89581a;
        cardShopUI.getClass();
        if (!((com.tencent.mm.sdk.platformtools.l2.a() || com.tencent.mm.sdk.platformtools.l2.b()) ? false : true)) {
            cardShopUI.L6();
        }
    }
}
