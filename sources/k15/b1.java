package k15;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class b1 extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285623a;

    public b1(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        this.f285623a = wSHalfScreenDraggableLayout;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
        if (wSHalfScreenDraggableLayout.f195694n) {
            return Math.max(i16, wSHalfScreenDraggableLayout.getMDialogHeight() - wSHalfScreenDraggableLayout.f195693m);
        }
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f285623a.getMDialogHeight();
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (i16 == 1) {
            WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
            if (wSHalfScreenDraggableLayout.f195694n && wSHalfScreenDraggableLayout.f195693m > 0) {
                View view2 = wSHalfScreenDraggableLayout.f195689f;
                if (!((view2 == null || (layoutParams2 = view2.getLayoutParams()) == null || layoutParams2.height != wSHalfScreenDraggableLayout.f195693m) ? false : true) && (view = wSHalfScreenDraggableLayout.f195689f) != null && (layoutParams = view.getLayoutParams()) != null) {
                    layoutParams.height = wSHalfScreenDraggableLayout.f195693m;
                    View view3 = wSHalfScreenDraggableLayout.f195689f;
                    if (view3 != null) {
                        view3.setLayoutParams(layoutParams);
                    }
                }
            }
            di5.p dragStatusBlock = wSHalfScreenDraggableLayout.getDragStatusBlock();
            if (dragStatusBlock != null) {
                dragStatusBlock.invoke("onHalfScreenHeightWillChange", WSHalfScreenDraggableLayout.a(wSHalfScreenDraggableLayout));
            }
        }
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
        if (kotlin.jvm.internal.o.b(changedView, wSHalfScreenDraggableLayout.f195689f)) {
            wSHalfScreenDraggableLayout.f195695o = i17;
            di5.l dragTranslationListener = wSHalfScreenDraggableLayout.getDragTranslationListener();
            if (dragTranslationListener != null) {
                dragTranslationListener.invoke(Float.valueOf((wSHalfScreenDraggableLayout.getMDialogHeight() - i17) / wSHalfScreenDraggableLayout.f195693m));
            }
        }
        if (changedView == wSHalfScreenDraggableLayout.f195689f && i17 >= wSHalfScreenDraggableLayout.getMDialogHeight()) {
            l();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        int top = releasedChild.getTop();
        float f18 = top;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
        boolean z16 = f18 <= wSHalfScreenDraggableLayout.getMSlideHeight();
        if (wSHalfScreenDraggableLayout.f195694n && top <= (wSHalfScreenDraggableLayout.getMDialogHeight() - wSHalfScreenDraggableLayout.f195693m) / 2) {
            WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout2 = this.f285623a;
            WSHalfScreenDraggableLayout.e(wSHalfScreenDraggableLayout2, top, wSHalfScreenDraggableLayout2.getMDialogHeight() - wSHalfScreenDraggableLayout.f195693m, 0L, null, null, new y0(wSHalfScreenDraggableLayout), 28, null);
        } else if (z16) {
            WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout3 = this.f285623a;
            WSHalfScreenDraggableLayout.e(wSHalfScreenDraggableLayout3, top, 0, 0L, null, null, new z0(wSHalfScreenDraggableLayout3), 28, null);
        } else {
            l();
        }
        wSHalfScreenDraggableLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
        if (!wSHalfScreenDraggableLayout.f195694n) {
            return false;
        }
        wSHalfScreenDraggableLayout.getClass();
        return true;
    }

    public final void l() {
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285623a;
        if (wSHalfScreenDraggableLayout.f195692i) {
            return;
        }
        wSHalfScreenDraggableLayout.f195692i = true;
        a1 a1Var = new a1(wSHalfScreenDraggableLayout);
        View view = wSHalfScreenDraggableLayout.f195689f;
        if (view != null) {
            WSHalfScreenDraggableLayout.e(wSHalfScreenDraggableLayout, view.getTop(), wSHalfScreenDraggableLayout.getMDialogHeight(), 0L, null, null, a1Var, 28, null);
        }
    }
}
