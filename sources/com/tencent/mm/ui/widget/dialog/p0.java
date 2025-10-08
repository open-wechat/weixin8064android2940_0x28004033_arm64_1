package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p0 implements tw4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f198557a;

    public p0(i1 i1Var) {
        this.f198557a = i1Var;
    }

    @Override // tw4.i
    public void a(ScrollView scrollView, int i16, int i17, int i18, int i19) {
        int measuredHeight = scrollView.getChildAt(0).getMeasuredHeight() - (scrollView.getHeight() + scrollView.getScrollY());
        i1 i1Var = this.f198557a;
        if (measuredHeight < 50) {
            View view = i1Var.X;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMBottomSheet$2", "onScrollChange", "(Landroid/widget/ScrollView;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$2", "onScrollChange", "(Landroid/widget/ScrollView;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = i1Var.X;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/widget/dialog/MMBottomSheet$2", "onScrollChange", "(Landroid/widget/ScrollView;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$2", "onScrollChange", "(Landroid/widget/ScrollView;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
