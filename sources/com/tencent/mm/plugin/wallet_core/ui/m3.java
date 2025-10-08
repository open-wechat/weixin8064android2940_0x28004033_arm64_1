package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f170455d;

    public m3(o3 o3Var) {
        this.f170455d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletChangeBankcardAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof String) {
            Intent intent = new Intent();
            String str = (String) view.getTag();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletChangeBankcardAdapter", "go to url %s", str);
            intent.putExtra("rawUrl", str);
            intent.putExtra("geta8key_username", nt0.w1.s());
            intent.putExtra("pay_channel", 1);
            Context context = this.f170455d.f170516d;
            int i16 = WalletChangeBankcardUI.A;
            com.tencent.mm.wallet_core.ui.r1.X(context, intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletChangeBankcardAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
