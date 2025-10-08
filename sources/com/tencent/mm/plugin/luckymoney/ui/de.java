package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class de implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138187d;

    public de(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138187d = luckyMoneyNewReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138187d;
        View view = luckyMoneyNewReceiveUI.B;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1$onAnimationStart$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1$onAnimationStart$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = luckyMoneyNewReceiveUI.f137631w;
        if (view2 != null) {
            view2.setBackgroundResource(R.color.a9e);
        }
        ImageView imageView = luckyMoneyNewReceiveUI.f137636y;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        ImageView imageView2 = luckyMoneyNewReceiveUI.f137639z;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(4);
    }
}
