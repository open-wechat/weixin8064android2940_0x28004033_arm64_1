package com.tencent.mm.plugin.story.ui.layout;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/layout/AvatarLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AvatarLayoutManager extends LinearLayoutManager {

    /* renamed from: v */
    public final int f161986v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarLayoutManager(Context context, int i16) {
        super(context, i16, false);
        o.g(context, "context");
        this.f161986v = a.b(context, 0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        super.P(i16, i17);
        W();
    }

    public final void W() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            o.d(childAt);
            int top = (childAt.getTop() + childAt.getBottom()) / 2;
            int height = getHeight() / 2;
            boolean z16 = true;
            if (childAt.getMeasuredHeight() - Math.abs(top - height) > this.f161986v) {
                float fMin = Math.min(1 - (Math.abs(r3) / (r5 - r6)), 1.0f);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(fMin));
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/layout/AvatarLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/story/ui/layout/AvatarLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/story/ui/layout/AvatarLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/story/ui/layout/AvatarLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (1.0f - childAt.getAlpha() >= 0.1f) {
                z16 = false;
            }
            childAt.setSelected(z16);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        super.onLayoutChildren(w2Var, e3Var);
        W();
    }
}
