package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class bb implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138106d;

    public bb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138106d = luckyMoneyNewPrepareUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$initView$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138106d;
            luckyMoneyNewPrepareUI.hideTenpayKB();
            luckyMoneyNewPrepareUI.hideVKB();
            WcPayKeyboard wcPayKeyboard = luckyMoneyNewPrepareUI.U1;
            if (wcPayKeyboard != null) {
                wcPayKeyboard.i();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$initView$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
