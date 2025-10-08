package com.tencent.mm.plugin.ipcall.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class e1 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134314d;

    public e1(IPCallContactUI iPCallContactUI) {
        this.f134314d = iPCallContactUI;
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
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$8", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        IPCallContactUI iPCallContactUI = this.f134314d;
        if (iPCallContactUI.f134089r == -1) {
            iPCallContactUI.f134089r = i16;
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$8", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        } else {
            if (iPCallContactUI.f134090s == -1) {
                iPCallContactUI.f134090s = i16;
            }
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$8", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$8", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        this.f134314d.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$8", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
