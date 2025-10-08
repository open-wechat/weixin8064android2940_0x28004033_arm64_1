package d94;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class b extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f209245a;

    public b(d dVar) {
        this.f209245a = dVar;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (kotlin.jvm.internal.o.b(child, this.f209245a.f209266g)) {
            m2.j("DragDownCloseLayout", "clampViewPositionVertical top:" + i16 + ", dy:" + i17, null);
        }
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f209245a.f209269m;
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        d dVar = this.f209245a;
        if (kotlin.jvm.internal.o.b(changedView, dVar.f209266g)) {
            float f16 = i17 / dVar.f209269m;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            di5.p pVar = dVar.f209265f;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), Float.valueOf(f16));
            }
            m2.j("DragDownCloseLayout", "onViewPositionChanged: top:" + i17 + ", mScreenHeight:" + dVar.f209269m, null);
        }
        if (changedView != dVar.f209266g || i17 < dVar.f209269m || dVar.f209270n) {
            return;
        }
        dVar.f209270n = true;
        di5.a onDragToClose = dVar.getOnDragToClose();
        if (onDragToClose != null) {
            onDragToClose.invoke();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        d dVar = this.f209245a;
        if (top <= dVar.f209268i) {
            androidx.customview.widget.l lVar = dVar.f209267h;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("mViewDragHelper");
                throw null;
            }
            lVar.s(0, 0);
        } else {
            androidx.customview.widget.l lVar2 = dVar.f209267h;
            if (lVar2 == null) {
                kotlin.jvm.internal.o.o("mViewDragHelper");
                throw null;
            }
            lVar2.s(0, dVar.f209269m);
        }
        dVar.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        return true;
    }
}
