package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.Set;

/* loaded from: classes10.dex */
public final class pd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138681d;

    public pd(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138681d = luckyMoneyNewReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138681d;
        Set set = luckyMoneyNewReceiveUI.f137640z1;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = luckyMoneyNewReceiveUI.f137635x1;
        kotlin.jvm.internal.m0.a(set).remove(y5Var != null ? y5Var.f137019z : null);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = luckyMoneyNewReceiveUI.f137635x1;
        if (y5Var2 != null) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var3 = luckyMoneyNewReceiveUI.f137635x1;
            String str = y5Var3 != null ? y5Var3.f137019z : null;
            ((o53.a) u0Var).getClass();
            y5Var2.f137008o = nt0.x1.c(str);
        }
        AppCompatActivity context = luckyMoneyNewReceiveUI.getContext();
        TextView textView = luckyMoneyNewReceiveUI.f137613m;
        Object[] objArr = new Object[1];
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var4 = luckyMoneyNewReceiveUI.f137635x1;
        objArr[0] = y5Var4 != null ? y5Var4.f137008o : null;
        com.tencent.mm.plugin.luckymoney.model.z4.E(context, textView, luckyMoneyNewReceiveUI.getString(R.string.goe, objArr));
    }
}
