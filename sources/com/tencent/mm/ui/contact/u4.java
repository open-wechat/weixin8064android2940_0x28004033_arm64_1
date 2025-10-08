package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class u4 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194256d;

    public u4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194256d = mMBaseSelectContactUI;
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
        ie0.a.b("com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        MMBaseSelectContactUI mMBaseSelectContactUI = this.f194256d;
        if (!mMBaseSelectContactUI.c7() && mMBaseSelectContactUI.f193526i != null) {
            ListView listView = mMBaseSelectContactUI.f193522e;
            View childAt = listView.getChildAt(listView.getFirstVisiblePosition());
            if (childAt == null || childAt.getTop() != 0) {
                View view = mMBaseSelectContactUI.f193531q;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = mMBaseSelectContactUI.f193531q;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (i16 < 2) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.n1((Boolean) rg0.j1.u().d().l(12296, null))) {
            rg0.j1.u().d().w(12296, Boolean.TRUE);
            tw4.d5 d5Var = mMBaseSelectContactUI.f193530p;
            if (d5Var != null) {
                d5Var.dismiss();
            }
            mMBaseSelectContactUI.f193530p = tw4.u7.o(mMBaseSelectContactUI, mMBaseSelectContactUI.getString(R.string.gqy), 4000L);
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 != 0) {
            MMBaseSelectContactUI mMBaseSelectContactUI = this.f194256d;
            mMBaseSelectContactUI.hideVKB();
            mMBaseSelectContactUI.O6();
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$6", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
