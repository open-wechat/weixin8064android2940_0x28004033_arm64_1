package com.tencent.mm.plugin.mv.ui.shake;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MusicShakeLyricLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final int f142106v;

    /* JADX WARN: Illegal instructions before constructor call */
    public MusicShakeLyricLayoutManager(Context context, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 1 : i16;
        z16 = (i17 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, z16);
        this.f142106v = is4.a.b(context, 0);
    }

    public final void W() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                int top = (childAt.getTop() + childAt.getBottom()) / 2;
                int height = getHeight() / 2;
                int measuredHeight = childAt.getMeasuredHeight();
                View viewFindViewById = childAt.findViewById(R.id.j7m);
                TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
                if ((textView != null ? textView.getLineCount() : 0) > 1) {
                    measuredHeight /= 2;
                    top = (top + childAt.getBottom()) / 2;
                }
                if (measuredHeight - Math.abs(top - height) > this.f142106v) {
                    float fMin = Math.min(1 - (Math.abs(r3) / (measuredHeight - r6)), 1.0f);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(fMin));
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricLayoutManager", "updateChild", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        W();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollVerticallyBy = super.scrollVerticallyBy(i16, w2Var, e3Var);
        W();
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        u uVar = new u(recyclerView.getContext());
        uVar.f7684a = i16;
        startSmoothScroll(uVar);
    }
}
