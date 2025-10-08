package e55;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f218927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f218928e;

    public z0(c1 c1Var, g0 g0Var) {
        this.f218927d = c1Var;
        this.f218928e = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        c1 c1Var = this.f218927d;
        c1Var.f218720b.k().getLocationOnScreen(iArr);
        int left = c1Var.c().getLeft();
        int top = c1Var.c().getTop();
        g0 g0Var = this.f218928e;
        int i16 = g0Var.f218795a + left;
        int i17 = g0Var.f218796b + top;
        int[] iArr2 = g0Var.f218797c;
        int i18 = iArr2[0] - iArr[0];
        int i19 = iArr2[1] - iArr[1];
        int iIntValue = ((Number) ((oh5.n) c1Var.f218727i).getValue()).intValue();
        int iH = is4.a.h(c1Var.f218719a, R.dimen.f36490c9);
        c1Var.d().setTranslationX(i18);
        c1Var.d().setTranslationY(i19);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = c1Var.d().animate().translationX(0.0f).translationY(0.0f);
        viewPropertyAnimatorTranslationY.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorTranslationY.setDuration(300L);
        viewPropertyAnimatorTranslationY.start();
        View viewE = c1Var.e();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "animOpen", "(Lcom/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$AnimViewParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewE, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "animOpen", "(Lcom/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$AnimViewParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewPropertyAnimatorTranslationY.setUpdateListener(new l0(c1Var, left, top, i16, i17, iIntValue, iH, 0.0f, 0.5f));
        viewPropertyAnimatorTranslationY.setListener(new m0(viewPropertyAnimatorTranslationY, c1Var));
    }
}
