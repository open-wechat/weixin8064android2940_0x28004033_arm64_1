package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBeforeDetailUI f138652d;

    public p(LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI) {
        this.f138652d = luckyMoneyBeforeDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI = this.f138652d;
        Intent intent = luckyMoneyBeforeDetailUI.getIntent().getIntExtra("key_swipe", 0) == 1 ? ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ma() ? new Intent(luckyMoneyBeforeDetailUI.getContext(), (Class<?>) LuckyMoneyNewSwipeDetailUI.class) : new Intent(luckyMoneyBeforeDetailUI.getContext(), (Class<?>) LuckyMoneySwipeDetailUI.class) : ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ma() ? new Intent(luckyMoneyBeforeDetailUI.getContext(), (Class<?>) LuckyMoneyNewDetailUI.class) : new Intent(luckyMoneyBeforeDetailUI.getContext(), (Class<?>) LuckyMoneyDetailUI.class);
        intent.putExtra("key_from_username", luckyMoneyBeforeDetailUI.f137292o);
        intent.putExtras(luckyMoneyBeforeDetailUI.getIntent());
        LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI2 = this.f138652d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyBeforeDetailUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBeforeDetailUI$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBeforeDetailUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyBeforeDetailUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBeforeDetailUI$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.sdk.platformtools.x3.i(new o(this), 500L);
    }
}
