package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f138735d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f138736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138737f;

    public r1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138737f = luckyMoneyDetailUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01a1  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r32, int r33) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.r1.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        if (recyclerView.getAdapter().getItemCount() == 0 || !this.f138735d) {
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        boolean z16 = true;
        if (linearLayoutManager.w() <= 0) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.w());
            if ((viewFindViewByPosition != null ? 0 - viewFindViewByPosition.getTop() : 0) <= 100) {
                z16 = false;
            }
        }
        if (this.f138736e != z16) {
            LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138737f;
            if (z16) {
                luckyMoneyDetailUI.getResources().getDrawable(R.drawable.f38705c91);
                luckyMoneyDetailUI.getClass();
            } else {
                luckyMoneyDetailUI.getClass();
            }
            this.f138736e = z16;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
