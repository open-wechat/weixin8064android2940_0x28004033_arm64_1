package j24;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w extends androidx.recyclerview.widget.v1 {

    /* renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f276435f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f276436g;

    private final int i(RecyclerView.LayoutManager layoutManager, View view, androidx.recyclerview.widget.t1 t1Var) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (layoutManager.getF92972n()) {
            topDecorationHeight = layoutManager.getLeftDecorationWidth(view);
            bottomDecorationHeight = layoutManager.getRightDecorationWidth(view);
        } else {
            topDecorationHeight = layoutManager.getTopDecorationHeight(view);
            bottomDecorationHeight = layoutManager.getBottomDecorationHeight(view);
        }
        return (t1Var.e(view) + ((t1Var.c(view) - (topDecorationHeight + bottomDecorationHeight)) / 2)) - (layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        m2.j("MicroMsg.PageScrollHelper", "LogStory: calculateDistanceToFinalSnap " + layoutManager.getPosition(targetView), null);
        int[] iArr = new int[2];
        if (layoutManager.getF92972n()) {
            androidx.recyclerview.widget.t1 t1Var = this.f276436g;
            if (t1Var == null || t1Var.f7911a != layoutManager) {
                this.f276436g = new androidx.recyclerview.widget.r1(layoutManager);
            }
            androidx.recyclerview.widget.t1 t1Var2 = this.f276436g;
            kotlin.jvm.internal.o.d(t1Var2);
            iArr[0] = i(layoutManager, targetView, t1Var2);
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.getF116385r()) {
            androidx.recyclerview.widget.t1 t1Var3 = this.f276435f;
            if (t1Var3 == null || t1Var3.f7911a != layoutManager) {
                this.f276435f = new androidx.recyclerview.widget.s1(layoutManager);
            }
            androidx.recyclerview.widget.t1 t1Var4 = this.f276435f;
            kotlin.jvm.internal.o.d(t1Var4);
            iArr[1] = i(layoutManager, targetView, t1Var4);
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
