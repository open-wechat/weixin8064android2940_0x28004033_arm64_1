package com.tencent.mm.plugin.emojicapture.ui.layout;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StickerLayoutManager extends LinearLayoutManager {

    /* renamed from: v */
    public final int f93246v;

    /* renamed from: w */
    public final int f93247w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerLayoutManager(Context context, int i16) {
        super(context, i16, false);
        o.g(context, "context");
        this.f93246v = context.getResources().getDimensionPixelSize(R.dimen.ve);
        this.f93247w = context.getResources().getDimensionPixelSize(R.dimen.dv);
    }

    public final void W() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                int position = getPosition(childAt);
                int left = (childAt.getLeft() + childAt.getRight()) / 2;
                int width = getWidth() / 2;
                int right = childAt.getRight() - childAt.getLeft();
                if (position == getItemCount() - 1 || Math.abs(left - width) < right / 2) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList);
                    a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    a.f(childAt, "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(Float.valueOf(0.3f));
                    Collections.reverse(arrayList2);
                    a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    a.f(childAt, "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        super.onLayoutChildren(recycler, state);
        W();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, recycler, state);
        W();
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        int width = ((getWidth() - this.f93246v) / 2) - this.f93247w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(width));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "scrollToPosition", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        a.f(this, "com/tencent/mm/plugin/emojicapture/ui/layout/StickerLayoutManager", "scrollToPosition", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 state, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(state, "state");
        Context context = recyclerView.getContext();
        o.f(context, "getContext(...)");
        iv1.a aVar = new iv1.a(context);
        aVar.f7684a = i16;
        startSmoothScroll(aVar);
    }
}
