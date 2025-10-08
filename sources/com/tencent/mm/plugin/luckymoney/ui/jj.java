package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class jj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kj f138443d;

    public jj(kj kjVar) {
        this.f138443d = kjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        kj kjVar = this.f138443d;
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = kjVar.f138491a;
        ((HashSet) luckyMoneyNotHookReceiveUI.f137833z1).remove(luckyMoneyNotHookReceiveUI.f137828x1.f137019z);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = kjVar.f138491a.f137828x1;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = kjVar.f138491a.f137828x1.f137019z;
        ((o53.a) u0Var).getClass();
        y5Var.f137008o = nt0.x1.c(str);
        AppCompatActivity context = kjVar.f138491a.getContext();
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI2 = kjVar.f138491a;
        com.tencent.mm.plugin.luckymoney.model.z4.E(context, luckyMoneyNotHookReceiveUI2.f137806m, luckyMoneyNotHookReceiveUI2.getString(R.string.goe, luckyMoneyNotHookReceiveUI2.f137828x1.f137008o));
    }
}
