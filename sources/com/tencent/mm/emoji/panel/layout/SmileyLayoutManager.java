package com.tencent.mm.emoji.panel.layout;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/emoji/panel/layout/SmileyLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SmileyLayoutManager extends GridLayoutManager {
    public final Rect D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmileyLayoutManager(Context context, int i16) {
        super(context, i16);
        o.g(context, "context");
        this.D = new Rect();
    }

    public final void e0() {
        Rect rect = this.D;
        if (rect.isEmpty()) {
            return;
        }
        Rect rect2 = new Rect();
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                float decoratedTop = 1.0f;
                if (getItemViewType(childAt) != 1) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList);
                    a.d(childAt, arrayList.toArray(), "com/tencent/mm/emoji/panel/layout/SmileyLayoutManager", "updateChildren", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    a.f(childAt, "com/tencent/mm/emoji/panel/layout/SmileyLayoutManager", "updateChildren", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setEnabled(true);
                } else {
                    getDecoratedBoundsWithMargins(childAt, rect2);
                    int decoratedRight = getDecoratedRight(childAt);
                    int decoratedBottom = getDecoratedBottom(childAt);
                    if (decoratedRight > rect.left && decoratedBottom > rect.top) {
                        decoratedTop = 1.0f - ((decoratedBottom - rect.top) / ((decoratedBottom - getDecoratedTop(childAt)) * 0.4f));
                    }
                    float f16 = decoratedTop;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(Float.valueOf(f16));
                    Collections.reverse(arrayList2);
                    a.d(childAt, arrayList2.toArray(), "com/tencent/mm/emoji/panel/layout/SmileyLayoutManager", "updateChildren", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    a.f(childAt, "com/tencent/mm/emoji/panel/layout/SmileyLayoutManager", "updateChildren", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setEnabled(((double) f16) > 0.7d);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        super.onLayoutChildren(w2Var, e3Var);
        e0();
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, w2Var, e3Var);
        e0();
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollVerticallyBy = super.scrollVerticallyBy(i16, w2Var, e3Var);
        e0();
        return iScrollVerticallyBy;
    }
}
