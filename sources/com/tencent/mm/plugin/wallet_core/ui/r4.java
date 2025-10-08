package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f170564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Dialog f170565f;

    public r4(String str, Context context, Dialog dialog) {
        this.f170563d = str;
        this.f170564e = context;
        this.f170565f = dialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        String str = this.f170563d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletIdCardTip", "go to url %s", str);
        intent.putExtra("rawUrl", str);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        com.tencent.mm.wallet_core.ui.r1.W(this.f170564e, intent);
        Dialog dialog = this.f170565f;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletIdCardTip$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
