package com.tencent.mm.plugin.card.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k3 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89670d;

    public k3(CardNewMsgUI cardNewMsgUI) {
        this.f89670d = cardNewMsgUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        CardNewMsgUI cardNewMsgUI = this.f89670d;
        if (!cardNewMsgUI.f89522m) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (absListView.getLastVisiblePosition() != absListView.getCount() - 1) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (gm1.t0.Ba().x0() > 0) {
            gm1.t0.Ba().f254462d.i("CardMsgInfo", " update CardMsgInfo set read_state = 0  where read_state = 1");
        } else {
            cardNewMsgUI.f89518f.t();
        }
        cardNewMsgUI.f89518f.f();
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
