package com.tencent.mm.ui.contact;

import android.util.SparseArray;
import android.view.View;
import android.widget.AbsListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class tb implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f194248d = new SparseArray(0);

    /* renamed from: e, reason: collision with root package name */
    public int f194249e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsSelectConversationUI f194250f;

    public tb(SnsSelectConversationUI snsSelectConversationUI) {
        this.f194250f = snsSelectConversationUI;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        int i19;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SnsSelectConversationUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        SnsSelectConversationUI snsSelectConversationUI = this.f194250f;
        ib ibVar = snsSelectConversationUI.L;
        if (ibVar != null) {
            ?? r102 = ibVar.f194126u;
            RelativeLayout relativeLayout = snsSelectConversationUI.D;
            int i26 = 0;
            if (relativeLayout != null) {
                if (i16 > r102) {
                    relativeLayout.setVisibility(0);
                    if (snsSelectConversationUI.L.G) {
                        snsSelectConversationUI.E.setBackground(snsSelectConversationUI.getContext().getResources().getDrawable(R.drawable.agd));
                        snsSelectConversationUI.F.setBackground(snsSelectConversationUI.getContext().getResources().getDrawable(R.drawable.agd));
                    }
                } else {
                    relativeLayout.setVisibility(8);
                }
            }
            this.f194249e = i16;
            View childAt = absListView.getChildAt(0);
            if (childAt != null) {
                SparseArray sparseArray = this.f194248d;
                sb sbVar = (sb) sparseArray.get(i16);
                if (sbVar == null) {
                    sbVar = new sb(this);
                }
                sbVar.f194235a = childAt.getHeight();
                sbVar.f194236b = childAt.getTop();
                sparseArray.append(i16, sbVar);
                int i27 = 0;
                while (true) {
                    i19 = this.f194249e;
                    if (i26 >= i19) {
                        break;
                    }
                    sb sbVar2 = (sb) sparseArray.get(i26);
                    if (sbVar2 != null) {
                        i27 += sbVar2.f194235a;
                    }
                    i26++;
                }
                sb sbVar3 = (sb) sparseArray.get(i19);
                if (sbVar3 == null) {
                    sbVar3 = new sb(this);
                }
                int i28 = i27 - sbVar3.f194236b;
                View view = snsSelectConversationUI.f193528n;
                if (view != null) {
                    view.setY(-i28);
                }
                MultiSelectContactView multiSelectContactView = snsSelectConversationUI.f193526i;
                if (multiSelectContactView != null) {
                    multiSelectContactView.setY(-i28);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsSelectConversationUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SnsSelectConversationUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsSelectConversationUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
