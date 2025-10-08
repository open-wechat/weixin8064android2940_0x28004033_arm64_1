package j15;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.halfscreen.HalfScreenPullDownCloseLayout;

/* loaded from: classes9.dex */
public final class e extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HalfScreenPullDownCloseLayout f276083a;

    public e(HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout) {
        this.f276083a = halfScreenPullDownCloseLayout;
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
        return this.f276083a.getMDialogHeight();
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = this.f276083a;
        if (changedView == halfScreenPullDownCloseLayout.f195637e && i17 >= halfScreenPullDownCloseLayout.getMDialogHeight()) {
            l();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = this.f276083a;
        if (top <= halfScreenPullDownCloseLayout.getMSlideHeight()) {
            androidx.customview.widget.l lVar = halfScreenPullDownCloseLayout.f195639g;
            if (lVar != null) {
                lVar.s(0, 0);
            }
        } else {
            l();
        }
        halfScreenPullDownCloseLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        int i17 = HalfScreenPullDownCloseLayout.f195635m;
        this.f276083a.getClass();
        return true;
    }

    public final void l() {
        Activity activity;
        HalfScreenPullDownCloseLayout halfScreenPullDownCloseLayout = this.f276083a;
        if (halfScreenPullDownCloseLayout.f195640h) {
            return;
        }
        halfScreenPullDownCloseLayout.f195640h = true;
        di5.a dragFinishInterceptor = halfScreenPullDownCloseLayout.getDragFinishInterceptor();
        if ((dragFinishInterceptor != null && ((Boolean) dragFinishInterceptor.invoke()).booleanValue()) || (activity = halfScreenPullDownCloseLayout.f195638f) == null) {
            return;
        }
        activity.finish();
    }
}
