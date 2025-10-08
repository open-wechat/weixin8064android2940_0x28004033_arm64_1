package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ge implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ Integer f138319d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138320e;

    public ge(Integer num, LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138319d = num;
        this.f138320e = luckyMoneyNewReceiveUI;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138320e;
        Integer num = this.f138319d;
        if (num == null || num.intValue() != 2) {
            ImageView imageView = luckyMoneyNewReceiveUI.f137636y;
            if (imageView != null) {
                imageView.postDelayed(new fe(luckyMoneyNewReceiveUI), 0L);
                return;
            }
            return;
        }
        View view = luckyMoneyNewReceiveUI.E;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = luckyMoneyNewReceiveUI.E;
        if (view2 != null) {
            view2.postDelayed(new de(luckyMoneyNewReceiveUI), 300L);
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
