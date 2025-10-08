package com.tencent.mm.plugin.wallet.balance.ui;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g86;
import wq4.nt;

/* loaded from: classes4.dex */
public class q implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168476a;

    public q(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f168476a = walletBalanceFetchUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WalletBalanceFetchUI", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        WalletBalanceFetchUI walletBalanceFetchUI = this.f168476a;
        walletBalanceFetchUI.N = null;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            walletBalanceFetchUI.f167769u.removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            LinkedList linkedList = ((nt) fVar.f66523d).f405985d;
            if (linkedList != null && !linkedList.isEmpty()) {
                Iterator it = ((nt) fVar.f66523d).f405985d.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    g86 g86Var = (g86) it.next();
                    TextView textView = new TextView(walletBalanceFetchUI.getContext());
                    com.tencent.mm.plugin.wallet_core.utils.y1.j(textView, g86Var);
                    if (i16 != 0) {
                        layoutParams.topMargin = is4.a.h(walletBalanceFetchUI.getContext(), R.dimen.f36380f);
                    }
                    walletBalanceFetchUI.f167769u.addView(textView, layoutParams);
                    i16++;
                }
            }
        }
        return null;
    }
}
