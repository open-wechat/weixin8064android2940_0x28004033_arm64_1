package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class jf extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final Map f164096d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f164097e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f164098f;

    /* renamed from: g, reason: collision with root package name */
    public int f164099g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164096d = new HashMap();
    }

    public static void C3(jf jfVar, int i16, int i17, Object obj) {
        Integer num = jfVar.f164098f;
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                RecyclerView recyclerView = jfVar.f164097e;
                RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int i18 = jfVar.f164099g;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i18));
                    arrayList.add(Integer.valueOf(iIntValue));
                    Collections.reverse(arrayList);
                    ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC", "tryScroll", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC", "tryScroll", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void B3(int i16, int i17, RecyclerView recyclerView, int i18) {
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(gridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC", "tryScroll", "(IILandroidx/recyclerview/widget/RecyclerView;I)V", "Undefined", "scrollToPosition", "(I)V");
            gridLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(gridLayoutManager, "com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC", "tryScroll", "(IILandroidx/recyclerview/widget/RecyclerView;I)V", "Undefined", "scrollToPosition", "(I)V");
        }
        this.f164098f = Integer.valueOf(i16);
        int i19 = -((i17 / 2) + 1);
        RecyclerView recyclerView2 = this.f164097e;
        int measuredHeight = (i19 * (recyclerView2 != null ? recyclerView2.getMeasuredHeight() : 0)) / 3;
        RecyclerView recyclerView3 = this.f164097e;
        this.f164099g = measuredHeight + (((recyclerView3 != null ? recyclerView3.getMeasuredHeight() : 0) * 2) / 3);
        C3(this, 0, 1, null);
        Objects.toString(recyclerView);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        RecyclerView recyclerView = this.f164097e;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iW);
            int top = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
            this.f164098f = Integer.valueOf(iW);
            this.f164099g = top;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
