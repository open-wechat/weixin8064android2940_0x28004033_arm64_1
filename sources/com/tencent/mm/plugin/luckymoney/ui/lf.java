package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class lf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f138525d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138526e;

    public lf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, int i16) {
        this.f138526e = luckyMoneyNewYearReceiveUIV2;
        this.f138525d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138526e;
        int i16 = this.f138525d;
        if (i16 == 0) {
            View view = luckyMoneyNewYearReceiveUIV2.G;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyNewYearReceiveUIV2.F.setVisibility(0);
            luckyMoneyNewYearReceiveUIV2.S6();
            return;
        }
        if (i16 == 1) {
            View view2 = luckyMoneyNewYearReceiveUIV2.G;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyNewYearReceiveUIV2.F.setVisibility(8);
            View view3 = luckyMoneyNewYearReceiveUIV2.S;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyNewYearReceiveUIV2.T.setVisibility(0);
            MMPAGView mMPAGView = luckyMoneyNewYearReceiveUIV2.T;
            if (mMPAGView != null) {
                mMPAGView.post(new kf(luckyMoneyNewYearReceiveUIV2, "start"));
                return;
            }
            return;
        }
        if (i16 == 2) {
            View view4 = luckyMoneyNewYearReceiveUIV2.G;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyNewYearReceiveUIV2.F.setVisibility(8);
            luckyMoneyNewYearReceiveUIV2.S6();
            LuckyMoneyNewYearReceiveUIV2.N6(luckyMoneyNewYearReceiveUIV2);
            return;
        }
        if (i16 != 3) {
            return;
        }
        View view5 = luckyMoneyNewYearReceiveUIV2.G;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyNewYearReceiveUIV2.F.setVisibility(8);
        luckyMoneyNewYearReceiveUIV2.H.setVisibility(8);
        luckyMoneyNewYearReceiveUIV2.f137680w.setVisibility(0);
        luckyMoneyNewYearReceiveUIV2.f137682x.setImageResource(R.raw.lucky_money_newyear_creat_loading);
        luckyMoneyNewYearReceiveUIV2.f137682x.setImageResource(R.drawable.aml);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        luckyMoneyNewYearReceiveUIV2.f137682x.startAnimation(rotateAnimation);
        luckyMoneyNewYearReceiveUIV2.M1.alive();
        com.tencent.mm.plugin.luckymoney.model.f4 f4Var = luckyMoneyNewYearReceiveUIV2.W;
        com.tencent.mm.plugin.luckymoney.model.r4.b(f4Var.f136618d, f4Var.f136619e);
    }
}
