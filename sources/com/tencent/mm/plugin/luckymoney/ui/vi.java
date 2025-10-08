package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class vi implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138926e;

    public vi(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI, int i16) {
        this.f138926e = luckyMoneyNotHookReceiveUI;
        this.f138925d = i16;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        int i16 = this.f138925d;
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138926e;
        if (i16 != 2) {
            luckyMoneyNotHookReceiveUI.f137829y.postDelayed(new ui(this), 0L);
            return;
        }
        View view = luckyMoneyNotHookReceiveUI.E;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI$21", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyNotHookReceiveUI.E.postDelayed(new si(this), 300L);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
