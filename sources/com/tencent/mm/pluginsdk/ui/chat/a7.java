package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f179869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v5 f179870e;

    public a7(n7 n7Var, v5 v5Var) {
        this.f179869d = n7Var;
        this.f179870e = v5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        n7 n7Var = this.f179869d;
        n7Var.f180121c.k().getLocationOnScreen(iArr);
        int left = n7Var.g().getLeft();
        int top = n7Var.g().getTop();
        v5 v5Var = this.f179870e;
        int i16 = v5Var.f180276a + left;
        int i17 = v5Var.f180277b + top;
        int[] iArr2 = v5Var.f180278c;
        int i18 = iArr2[0] - iArr[0];
        int i19 = iArr2[1] - iArr[1];
        int iIntValue = ((Number) ((oh5.n) n7Var.f180144z).getValue()).intValue();
        int iH = is4.a.h(n7Var.f(), R.dimen.f36490c9);
        n7Var.h().setTranslationX(i18);
        n7Var.h().setTranslationY(i19);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = n7Var.h().animate().translationX(0.0f).translationY(0.0f);
        viewPropertyAnimatorTranslationY.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorTranslationY.setDuration(300L);
        viewPropertyAnimatorTranslationY.start();
        View viewI = n7Var.i();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewI, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "animOpen", "(Lcom/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$AnimViewParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper", "animOpen", "(Lcom/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$AnimViewParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n7Var.t();
        viewPropertyAnimatorTranslationY.setUpdateListener(new c6(n7Var, left, top, i16, i17, iIntValue, iH, 0.0f, 0.5f));
        viewPropertyAnimatorTranslationY.setListener(new d6(viewPropertyAnimatorTranslationY, n7Var));
    }
}
