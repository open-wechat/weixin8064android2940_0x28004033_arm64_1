package com.tencent.mm.ui.contact;

import android.widget.AbsListView;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194073d;

    public m(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194073d = addressUIFragment;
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
        ie0.a.b("com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$18", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i16 < 2) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$18", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        AddressUI.AddressUIFragment addressUIFragment = this.f194073d;
        if (!addressUIFragment.f193386x) {
            addressUIFragment.f193386x = true;
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$18", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$18", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$18", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
