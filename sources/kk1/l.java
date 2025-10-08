package kk1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f290842a;

    public l(m mVar) {
        this.f290842a = mVar;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        o.g(child, "child");
        if (o.b(child, this.f290842a.f290846g)) {
            m2.j("DragDownCloseLayout", "clampViewPositionVertical top:" + i16 + ", dy:" + i17, null);
        }
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        o.g(child, "child");
        return this.f290842a.f290849m;
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        o.g(changedView, "changedView");
        m mVar = this.f290842a;
        if (o.b(changedView, mVar.f290846g)) {
            float f16 = i17 / mVar.f290849m;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            p pVar = mVar.f290845f;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), Float.valueOf(f16));
            }
            m2.j("DragDownCloseLayout", "onViewPositionChanged: top:" + i17 + ", mScreenHeight:" + mVar.f290849m, null);
        }
        if (changedView != mVar.f290846g || i17 < mVar.f290849m || mVar.f290850n) {
            return;
        }
        mVar.f290850n = true;
        di5.a onDragToClose = mVar.getOnDragToClose();
        if (onDragToClose != null) {
            onDragToClose.invoke();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        m mVar = this.f290842a;
        if (top <= mVar.f290848i) {
            androidx.customview.widget.l lVar = mVar.f290847h;
            if (lVar == null) {
                o.o("mViewDragHelper");
                throw null;
            }
            lVar.s(0, 0);
        } else {
            androidx.customview.widget.l lVar2 = mVar.f290847h;
            if (lVar2 == null) {
                o.o("mViewDragHelper");
                throw null;
            }
            lVar2.s(0, mVar.f290849m);
        }
        mVar.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        o.g(child, "child");
        return true;
    }
}
