package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l8 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f138512d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f138513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138514f;

    public l8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138514f = luckyMoneyNewDetailUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0240  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r35, int r36) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.l8.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        boolean z16 = true;
        if ((adapter != null && adapter.getItemCount() == 0) || !this.f138512d) {
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if ((linearLayoutManager != null ? linearLayoutManager.w() : 0) <= 0) {
            View viewFindViewByPosition = linearLayoutManager != null ? linearLayoutManager.findViewByPosition(linearLayoutManager.w()) : null;
            if ((viewFindViewByPosition != null ? 0 - viewFindViewByPosition.getTop() : 0) <= 100) {
                z16 = false;
            }
        }
        if (this.f138513e != z16) {
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138514f;
            if (z16) {
                luckyMoneyNewDetailUI.getResources().getDrawable(R.drawable.f38705c91);
                luckyMoneyNewDetailUI.getClass();
            } else {
                luckyMoneyNewDetailUI.getClass();
            }
            this.f138513e = z16;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
