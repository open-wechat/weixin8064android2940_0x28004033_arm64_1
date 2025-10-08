package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.th1;

/* loaded from: classes3.dex */
public final class xm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f113639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f113641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(zm zmVar, kotlin.jvm.internal.c0 c0Var, th1 th1Var) {
        super(1);
        this.f113639d = zmVar;
        this.f113640e = c0Var;
        this.f113641f = th1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        zm zmVar = this.f113639d;
        View view = zmVar.f113820z1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateProfile$1$3", "invoke", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateProfile$1$3", "invoke", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget = zmVar.B1;
        if (finderLiveVisitorFinderDetailWidget != null) {
            finderLiveVisitorFinderDetailWidget.setVisibility(0);
        }
        FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget2 = zmVar.B1;
        th1 th1Var = this.f113641f;
        if (finderLiveVisitorFinderDetailWidget2 != null) {
            finderLiveVisitorFinderDetailWidget2.setOnClickListener(new wm(zmVar, str, th1Var));
        }
        kotlin.jvm.internal.c0 c0Var = this.f113640e;
        if (!c0Var.f292771d) {
            zmVar.d0(zmVar.W(zmVar.Q), Integer.valueOf(th1Var.getInteger(7)), 1);
            zm.Q(zmVar, 1, zmVar.W(zmVar.Q), Integer.valueOf(th1Var.getInteger(7)));
            c0Var.f292771d = true;
        }
        return oh5.f0.f319900a;
    }
}
