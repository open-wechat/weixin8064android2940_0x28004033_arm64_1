package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class ah implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138048e;

    public ah(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2, int i16) {
        this.f138048e = luckyMoneyNewYearSendUIV2;
        this.f138047d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138048e;
        int i16 = this.f138047d;
        luckyMoneyNewYearSendUIV2.A2 = i16;
        int i17 = luckyMoneyNewYearSendUIV2.J1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            luckyMoneyNewYearSendUIV2.f137742m.setVisibility(0);
            View view = luckyMoneyNewYearSendUIV2.f137744n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = luckyMoneyNewYearSendUIV2.f137748p;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
        }
        luckyMoneyNewYearSendUIV2.f137742m.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "exchangeExpressionState() state:%s", Integer.valueOf(i16));
        switch (i16) {
            case 0:
                View view3 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137746o.setText("");
                View view4 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                break;
            case 1:
                if (luckyMoneyNewYearSendUIV2.R1 != null) {
                    luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
                    HBReportNewStruct hBReportNewStruct = luckyMoneyNewYearSendUIV2.S1;
                    hBReportNewStruct.f55579d = 4L;
                    hBReportNewStruct.k();
                }
                luckyMoneyNewYearSendUIV2.R1 = luckyMoneyNewYearSendUIV2.Q1;
                int i18 = luckyMoneyNewYearSendUIV2.V1;
                if (i18 == 0) {
                    com.tencent.mm.feature.emoji.api.j6 j6Var = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                    IEmojiInfo iEmojiInfo = luckyMoneyNewYearSendUIV2.Q1;
                    ((com.tencent.mm.feature.emoji.z1) j6Var).getClass();
                    if (ru1.m.j(iEmojiInfo)) {
                        luckyMoneyNewYearSendUIV2.U1 = 2;
                    } else {
                        com.tencent.mm.feature.emoji.api.j6 j6Var2 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                        IEmojiInfo iEmojiInfo2 = luckyMoneyNewYearSendUIV2.Q1;
                        ((com.tencent.mm.feature.emoji.z1) j6Var2).getClass();
                        if (ru1.m.o(iEmojiInfo2)) {
                            luckyMoneyNewYearSendUIV2.U1 = 4;
                        } else {
                            luckyMoneyNewYearSendUIV2.U1 = 3;
                        }
                    }
                } else if (i18 == 1) {
                    luckyMoneyNewYearSendUIV2.U1 = 2;
                    luckyMoneyNewYearSendUIV2.X1++;
                } else if (i18 == 2) {
                    com.tencent.mm.feature.emoji.api.j6 j6Var3 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                    IEmojiInfo iEmojiInfo3 = luckyMoneyNewYearSendUIV2.Q1;
                    ((com.tencent.mm.feature.emoji.z1) j6Var3).getClass();
                    if (ru1.m.j(iEmojiInfo3)) {
                        luckyMoneyNewYearSendUIV2.U1 = 2;
                        luckyMoneyNewYearSendUIV2.f137727a2++;
                    } else {
                        com.tencent.mm.feature.emoji.api.j6 j6Var4 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                        IEmojiInfo iEmojiInfo4 = luckyMoneyNewYearSendUIV2.Q1;
                        ((com.tencent.mm.feature.emoji.z1) j6Var4).getClass();
                        if (ru1.m.o(iEmojiInfo4)) {
                            luckyMoneyNewYearSendUIV2.U1 = 4;
                            luckyMoneyNewYearSendUIV2.Z1++;
                        } else {
                            luckyMoneyNewYearSendUIV2.U1 = 3;
                            luckyMoneyNewYearSendUIV2.Y1++;
                        }
                    }
                }
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                View view5 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137761t.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137752q.setVisibility(0);
                luckyMoneyNewYearSendUIV2.f137755r.setVisibility(0);
                View view7 = luckyMoneyNewYearSendUIV2.f137758s;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view8 = luckyMoneyNewYearSendUIV2.f137764u;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137767v.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137770w.setVisibility(8);
                break;
            case 2:
                View view9 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList9 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view10 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(0);
                Collections.reverse(arrayList10);
                ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137761t.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137752q.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137755r.setVisibility(8);
                View view11 = luckyMoneyNewYearSendUIV2.f137758s;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view12 = luckyMoneyNewYearSendUIV2.f137764u;
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137767v.setVisibility(0);
                luckyMoneyNewYearSendUIV2.f137770w.setVisibility(8);
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                break;
            case 3:
                View view13 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList13 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList13.add(8);
                Collections.reverse(arrayList13);
                ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                View view14 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(0);
                Collections.reverse(arrayList14);
                ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137761t.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137752q.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137755r.setVisibility(8);
                View view15 = luckyMoneyNewYearSendUIV2.f137758s;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(view15, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view16 = luckyMoneyNewYearSendUIV2.f137764u;
                ArrayList arrayList16 = new ArrayList();
                arrayList16.add(8);
                Collections.reverse(arrayList16);
                ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view16.setVisibility(((Integer) arrayList16.get(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137767v.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137770w.setVisibility(0);
                luckyMoneyNewYearSendUIV2.f137773x.setImageResource(R.raw.lucky_money_newyear_creat_loading);
                break;
            case 4:
                View view17 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList17 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList17.add(0);
                Collections.reverse(arrayList17);
                ie0.a.d(view17, arrayList17.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view17.setVisibility(((Integer) arrayList17.get(0)).intValue());
                ie0.a.f(view17, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137746o.setText(R.string.f48262gm1);
                View view18 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(8);
                Collections.reverse(arrayList18);
                ie0.a.d(view18, arrayList18.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view18.setVisibility(((Integer) arrayList18.get(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                break;
            case 5:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "setPAGDataAndStart\uff1a%s", luckyMoneyNewYearSendUIV2.f137771w1);
                luckyMoneyNewYearSendUIV2.f137740l1.post(new qh(luckyMoneyNewYearSendUIV2));
                break;
            case 6:
                View view19 = luckyMoneyNewYearSendUIV2.f137744n;
                ArrayList arrayList19 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList19.add(8);
                Collections.reverse(arrayList19);
                ie0.a.d(view19, arrayList19.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view19.setVisibility(((Integer) arrayList19.get(0)).intValue());
                ie0.a.f(view19, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view20 = luckyMoneyNewYearSendUIV2.f137748p;
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(0);
                Collections.reverse(arrayList20);
                ie0.a.d(view20, arrayList20.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view20.setVisibility(((Integer) arrayList20.get(0)).intValue());
                ie0.a.f(view20, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137761t.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137752q.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137755r.setVisibility(8);
                View view21 = luckyMoneyNewYearSendUIV2.f137758s;
                ArrayList arrayList21 = new ArrayList();
                arrayList21.add(8);
                Collections.reverse(arrayList21);
                ie0.a.d(view21, arrayList21.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view21.setVisibility(((Integer) arrayList21.get(0)).intValue());
                ie0.a.f(view21, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view22 = luckyMoneyNewYearSendUIV2.f137764u;
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(8);
                Collections.reverse(arrayList22);
                ie0.a.d(view22, arrayList22.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view22.setVisibility(((Integer) arrayList22.get(0)).intValue());
                ie0.a.f(view22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$17", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyNewYearSendUIV2.f137767v.setVisibility(8);
                luckyMoneyNewYearSendUIV2.f137770w.setVisibility(0);
                luckyMoneyNewYearSendUIV2.f137773x.setImageResource(R.drawable.aml);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                luckyMoneyNewYearSendUIV2.f137773x.startAnimation(rotateAnimation);
                luckyMoneyNewYearSendUIV2.f137763t2.alive();
                com.tencent.mm.plugin.luckymoney.model.r4.b(luckyMoneyNewYearSendUIV2.f137765u1, luckyMoneyNewYearSendUIV2.f137768v1);
                LuckyMoneyNewYearSendUIV2.O6(luckyMoneyNewYearSendUIV2);
                break;
        }
    }
}
