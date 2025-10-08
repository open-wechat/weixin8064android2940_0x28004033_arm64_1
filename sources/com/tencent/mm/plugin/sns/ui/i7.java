package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class i7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f158792d;

    /* renamed from: e */
    public final /* synthetic */ View f158793e;

    /* renamed from: f */
    public final /* synthetic */ m7 f158794f;

    public i7(m7 m7Var, View view, View view2) {
        this.f158794f = m7Var;
        this.f158792d = view;
        this.f158793e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper$1");
        View view = this.f158793e;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        m7 m7Var = this.f158794f;
        m7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("initOpenIMView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OpenIMUnlikeHelper", "initOpenIMView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OpenIMUnlikeHelper", "initOpenIMView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m7Var.f159909g = true;
        j7 j7Var = new j7(m7Var);
        Animation animation = m7Var.f159907e;
        animation.setAnimationListener(j7Var);
        view.startAnimation(animation);
        SnsMethodCalculate.markEndTimeMs("initOpenIMView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper$1");
    }
}
