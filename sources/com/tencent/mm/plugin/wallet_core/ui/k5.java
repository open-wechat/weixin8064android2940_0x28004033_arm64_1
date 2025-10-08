package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class k5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f170340d;

    /* renamed from: e */
    public final /* synthetic */ String f170341e;

    /* renamed from: f */
    public final /* synthetic */ String f170342f;

    /* renamed from: g */
    public final /* synthetic */ String f170343g;

    /* renamed from: h */
    public final /* synthetic */ int f170344h;

    /* renamed from: i */
    public final /* synthetic */ String f170345i;

    /* renamed from: m */
    public final /* synthetic */ WalletOrderInfoNewUI f170346m;

    public k5(WalletOrderInfoNewUI walletOrderInfoNewUI, String str, String str2, String str3, String str4, int i16, String str5) {
        this.f170346m = walletOrderInfoNewUI;
        this.f170340d = str;
        this.f170341e = str2;
        this.f170342f = str3;
        this.f170343g = str4;
        this.f170344h = i16;
        this.f170345i = str5;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "leadViewInfo click jump status", null);
        e64.q qVar = new e64.q();
        qVar.f219305d = this.f170340d;
        qVar.f219306e = this.f170341e;
        s44.i1 i1Var = new s44.i1(null);
        i1Var.f219005d = this.f170342f;
        i1Var.f219006e = qVar;
        i1Var.f219013o = String.valueOf(8);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170346m;
        g0Var.c(24498, 1, walletOrderInfoNewUI.f169997q);
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ya(walletOrderInfoNewUI.getContext(), i1Var, new j5(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
