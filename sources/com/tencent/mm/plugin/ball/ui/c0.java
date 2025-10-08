package com.tencent.mm.plugin.ball.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f87865d;

    public c0(d0 d0Var) {
        this.f87865d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f87865d;
        wh1.w wVar = d0Var.f87870g;
        if (wVar == null || wVar.getContentView() == null) {
            return;
        }
        View contentView = d0Var.f87870g.getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/FloatBallSwipeTransformationHelper$3$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/ball/ui/FloatBallSwipeTransformationHelper$3$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
