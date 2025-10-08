package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.AbsListView;
import java.util.ArrayList;
import wq4.kw4;

/* loaded from: classes10.dex */
public class h4 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw4 f168177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168178e;

    public h4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, kw4 kw4Var) {
        this.f168178e = walletLqtPlanDetailUI;
        this.f168177d = kw4Var;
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
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "doPlanOrderList more", null);
            WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168178e;
            if (!walletLqtPlanDetailUI.C) {
                walletLqtPlanDetailUI.M6(this.f168177d.f403519p, walletLqtPlanDetailUI.B, 6);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
