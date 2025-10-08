package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f170272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f170273f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170274g;

    public h5(WalletOrderInfoNewUI walletOrderInfoNewUI, String str, String str2, int i16) {
        this.f170274g = walletOrderInfoNewUI;
        this.f170271d = str;
        this.f170272e = str2;
        this.f170273f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f170273f;
        Integer numValueOf = Integer.valueOf(i16);
        String str = this.f170274g.f169997q;
        String str2 = this.f170271d;
        String str3 = this.f170272e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "leadViewInfo click app username\uff1a%s\uff0cpath\uff1a%s\uff0cversion\uff1a%s ,mTransactionId\uff1a%s", str2, str3, numValueOf, str);
        com.tencent.mm.wallet_core.ui.r1.d0(str2, str3, i16, 8);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
