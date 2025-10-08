package k15;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;

/* loaded from: classes9.dex */
public final class f extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchDraggableLayout f285640a;

    public f(CircleToSearchDraggableLayout circleToSearchDraggableLayout) {
        this.f285640a = circleToSearchDraggableLayout;
    }

    public static void l(f fVar, int i16, int i17, di5.l lVar, di5.a aVar, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            lVar = null;
        }
        if ((i18 & 8) != 0) {
            aVar = null;
        }
        fVar.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(200L);
        d dVar = new d(fVar.f285640a, lVar);
        c cVar = new c(aVar, valueAnimatorOfInt, dVar);
        valueAnimatorOfInt.addUpdateListener(dVar);
        valueAnimatorOfInt.addListener(cVar);
        valueAnimatorOfInt.start();
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (i16 >= 0 && i16 <= this.f285640a.getMDialogHeight()) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f285640a.getMDialogHeight();
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        CircleToSearchDraggableLayout circleToSearchDraggableLayout;
        di5.p dragStatusBlock;
        if (i16 != 1 || (dragStatusBlock = (circleToSearchDraggableLayout = this.f285640a).getDragStatusBlock()) == null) {
            return;
        }
        dragStatusBlock.invoke("STATE_WILL_CHANGE_HEIGHT", String.valueOf(circleToSearchDraggableLayout.getCurVisiblePercent()));
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285640a;
        if (kotlin.jvm.internal.o.b(changedView, circleToSearchDraggableLayout.f195664f)) {
            circleToSearchDraggableLayout.f195668m = i17;
            di5.l dragTranslationListener = circleToSearchDraggableLayout.getDragTranslationListener();
            if (dragTranslationListener != null) {
                dragTranslationListener.invoke(Float.valueOf((circleToSearchDraggableLayout.getMDialogHeight() - i17) / circleToSearchDraggableLayout.getMDialogHeight()));
            }
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        int top = releasedChild.getTop();
        double d16 = top;
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285640a;
        if (d16 <= circleToSearchDraggableLayout.getMDialogHeight() * 0.2d) {
            l(this, top, 0, null, new a(circleToSearchDraggableLayout), 4, null);
        } else if (d16 < circleToSearchDraggableLayout.getMDialogHeight() * 0.8d) {
            l(this, top, (int) (circleToSearchDraggableLayout.getMDialogHeight() * 0.35d), null, new b(circleToSearchDraggableLayout), 4, null);
        } else if (!circleToSearchDraggableLayout.f195667i) {
            circleToSearchDraggableLayout.f195667i = true;
            e eVar = new e(circleToSearchDraggableLayout);
            View view = circleToSearchDraggableLayout.f195664f;
            if (view != null) {
                l(this, view.getTop(), circleToSearchDraggableLayout.getMDialogHeight(), null, eVar, 4, null);
            }
        }
        circleToSearchDraggableLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        int i17 = CircleToSearchDraggableLayout.f195661q;
        CircleToSearchDraggableLayout circleToSearchDraggableLayout = this.f285640a;
        circleToSearchDraggableLayout.getClass();
        return kotlin.jvm.internal.o.b(child, circleToSearchDraggableLayout.f195664f);
    }
}
