package com.tencent.mm.plugin.flash.action;

import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f128994d;

    public y(a0 a0Var) {
        this.f128994d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f128994d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) a0Var.f128918e.f128876n.getLayoutParams();
        layoutParams.topMargin = (int) (a0Var.f128918e.f128870e.getCircleY() - (a0Var.f128918e.f128876n.getWidth() / 2));
        a0Var.f128918e.f128876n.setLayoutParams(layoutParams);
        a0Var.f128918e.f128876n.setVisibility(0);
        View view = a0Var.f128918e.f128878p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout$8$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout$8$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
