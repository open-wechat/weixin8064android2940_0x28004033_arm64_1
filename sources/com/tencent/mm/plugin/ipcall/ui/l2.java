package com.tencent.mm.plugin.ipcall.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class l2 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallMsgUI f134423d;

    public l2(IPCallMsgUI iPCallMsgUI) {
        this.f134423d = iPCallMsgUI;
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
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$5", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (absListView.getLastVisiblePosition() != absListView.getCount() - 1) {
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$5", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        IPCallMsgUI iPCallMsgUI = this.f134423d;
        q2 q2Var = iPCallMsgUI.f134162f;
        int i17 = q2Var.f134511o;
        int i18 = q2Var.f134512p;
        if (i17 >= i18) {
            IPCallMsgUI iPCallMsgUI2 = q2Var.f134513q;
            if (iPCallMsgUI2.f134163g.getParent() != null) {
                iPCallMsgUI2.f134161e.removeFooterView(iPCallMsgUI2.f134163g);
            }
        } else {
            int i19 = i17 + 10;
            q2Var.f134511o = i19;
            if (i19 > i18) {
                q2Var.f134511o = i18;
                int i26 = i18 % 10;
            }
        }
        iPCallMsgUI.f134162f.onNotifyChange(null, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$5", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
