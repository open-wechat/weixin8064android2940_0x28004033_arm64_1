package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168249d;

    public m1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168249d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        WalletLqtDetailUI walletLqtDetailUI = this.f168249d;
        intent.putExtra("feed_object_id", ah0.v.Y(walletLqtDetailUI.f167923g.R.f395776m.f398319e));
        intent.putExtra("feed_object_nonceId", walletLqtDetailUI.f167923g.R.f395776m.f398320f);
        intent.putExtra("key_comment_scene", 1);
        intent.putExtra("tab_type", 1001);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.w(walletLqtDetailUI.getContext(), intent, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$37", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
