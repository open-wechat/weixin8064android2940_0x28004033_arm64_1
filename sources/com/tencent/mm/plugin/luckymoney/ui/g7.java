package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.u4 f138305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f138306f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f138307g;

    public g7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.u4 u4Var, TextView textView, String str) {
        this.f138304d = luckyMoneyNewDetailUI;
        this.f138305e = u4Var;
        this.f138306f = textView;
        this.f138307g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138304d;
        Set set = luckyMoneyNewDetailUI.f137505l2;
        com.tencent.mm.plugin.luckymoney.model.u4 u4Var = this.f138305e;
        ((HashSet) set).remove(u4Var != null ? u4Var.f136932n : null);
        TextView textView = this.f138306f;
        if ((textView != null ? textView.getTag() : null) != null) {
            Object tag = textView.getTag();
            if (kotlin.jvm.internal.o.b(this.f138307g, tag instanceof String ? (String) tag : null)) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewDetailUI.getContext(), textView, u4Var != null ? u4Var.f136925d : null);
            }
        }
    }
}
