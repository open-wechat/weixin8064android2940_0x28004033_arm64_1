package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k1 f167641a = new k1();

    public final int a(Activity activity, String url, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        f1 f1Var = g1.f167611d;
        f1 f1Var2 = g1.f167611d;
        int i16 = bundle.getInt("fromScene", 0);
        f1Var.getClass();
        for (g1 g1Var : g1.values()) {
            if (g1Var.ordinal() == i16) {
                String string = bundle.getString("bindSerial");
                String string2 = bundle.getString("amountString");
                if (wk5.i0.w(url, "weixin://wcpay/lqt/detail", false)) {
                    b3.b(url);
                    Intent intent = new Intent();
                    intent.putExtra("key_account_type", 1);
                    oq4.l.n(activity, "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent, 32769);
                    return 32769;
                }
                if (!wk5.i0.w(url, "weixin://wcpay/lqt/save", false)) {
                    return -1;
                }
                b3.b(url);
                String strA = b3.a(url);
                Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(activity, false, false, null);
                e1 e1Var = new e1(activity);
                e1Var.a(new i1(dialogE, activity, g1Var, e1Var, strA, string2, string), new j1(activity, dialogE));
                return 32770;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
