package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f138962d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f138963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138964f;

    public w(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI) {
        this.f138964f = luckyMoneyBusiDetailUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i18 == 0 || !this.f138962d) {
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        boolean z16 = true;
        if (i16 <= 0) {
            View childAt = absListView.getChildAt(i16);
            if ((childAt != null ? 0 - childAt.getTop() : 0) <= 100) {
                z16 = false;
            }
        }
        if (this.f138963e != z16) {
            LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f138964f;
            if (z16) {
                luckyMoneyBusiDetailUI.getResources().getDrawable(R.drawable.f38705c91);
                luckyMoneyBusiDetailUI.getClass();
            } else {
                luckyMoneyBusiDetailUI.getClass();
            }
            this.f138963e = z16;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (absListView.getCount() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        boolean z16 = true;
        if (i16 == 0) {
            if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
                LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f138964f;
                com.tencent.mm.plugin.luckymoney.model.e4 e4Var = luckyMoneyBusiDetailUI.f137284e;
                if (e4Var.f136585g.isEmpty() && e4Var.f136584f.isEmpty()) {
                    z16 = false;
                }
                if (!z16) {
                    luckyMoneyBusiDetailUI.B = false;
                }
                if (luckyMoneyBusiDetailUI.A && !luckyMoneyBusiDetailUI.B) {
                    luckyMoneyBusiDetailUI.N6();
                }
            }
            this.f138962d = false;
        } else if (i16 == 1) {
            this.f138962d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
