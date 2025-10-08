package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f138255e;

    public f2(g2 g2Var, String str) {
        this.f138255e = g2Var;
        this.f138254d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g2 g2Var = this.f138255e;
        ((HashSet) g2Var.f138297b.f137381l2).remove(this.f138254d);
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = g2Var.f138296a;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = g2Var.f138296a.Q;
        ((o53.a) u0Var).getClass();
        z0Var.f137026i = nt0.x1.c(str);
        AppCompatActivity context = g2Var.f138297b.getContext();
        LuckyMoneyDetailUI luckyMoneyDetailUI = g2Var.f138297b;
        com.tencent.mm.plugin.luckymoney.model.z4.E(context, luckyMoneyDetailUI.f137388p, luckyMoneyDetailUI.getString(R.string.god, g2Var.f138296a.f137026i));
    }
}
