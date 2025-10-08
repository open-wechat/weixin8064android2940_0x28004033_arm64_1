package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class s8 extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t8 f190147a;

    public s8(t8 t8Var) {
        this.f190147a = t8Var;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f190147a.f190207m;
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        Window window;
        kotlin.jvm.internal.o.g(changedView, "changedView");
        t8 t8Var = this.f190147a;
        r8 dialogActivityPullDownCallback = t8Var.getDialogActivityPullDownCallback();
        if (dialogActivityPullDownCallback != null) {
            ia iaVar = ((ha) dialogActivityPullDownCallback).f189592a;
            int i26 = iaVar.f189617f - i17;
            iaVar.f189628t = Integer.valueOf(i26);
            ((y9) iaVar.f189616e).b(i26, iaVar.f189617f);
        }
        if (changedView != t8Var.f190203f || i17 < t8Var.f190207m || t8Var.f190208n) {
            return;
        }
        t8Var.f190208n = true;
        Activity activity = t8Var.f190204g;
        if (activity != null) {
            activity.finish();
        }
        View view = t8Var.f190203f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/DialogActivityPullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/DialogActivityPullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Activity activity2 = t8Var.f190204g;
        View decorView = (activity2 == null || (window = activity2.getWindow()) == null) ? null : window.getDecorView();
        if (decorView == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        View view2 = decorView;
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/DialogActivityPullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        decorView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/DialogActivityPullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        t8 t8Var = this.f190147a;
        if (top <= t8Var.f190206i) {
            t8Var.getDialogActivityPullDownCallback();
            androidx.customview.widget.l lVar = t8Var.f190205h;
            if (lVar != null) {
                lVar.s(0, 0);
            }
        } else {
            r8 dialogActivityPullDownCallback = t8Var.getDialogActivityPullDownCallback();
            if (dialogActivityPullDownCallback != null) {
                ia iaVar = ((ha) dialogActivityPullDownCallback).f189592a;
                iaVar.f189629u = true;
                ((oh5.n) iaVar.f189624p).getValue();
            }
            androidx.customview.widget.l lVar2 = t8Var.f190205h;
            if (lVar2 != null) {
                lVar2.s(0, t8Var.f190207m);
            }
        }
        t8Var.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        ViewGroup viewGroup = this.f190147a.f190202e;
        if (viewGroup == null) {
            return true;
        }
        viewGroup.setBackgroundColor(0);
        return true;
    }
}
