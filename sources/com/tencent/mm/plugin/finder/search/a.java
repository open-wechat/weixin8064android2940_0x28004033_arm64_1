package com.tencent.mm.plugin.finder.search;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f118171e;

    public a(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI, int i16) {
        this.f118170d = finderContactSearchIncludeFollowUI;
        this.f118171e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchInfo");
        wl2 wl2Var = (wl2) tag;
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118170d;
        finderContactSearchIncludeFollowUI.getClass();
        boolean z16 = false;
        FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
        if (finderContact != null) {
            if ((finderContact.getUser_flag() & 4) != 0) {
                z16 = true;
            }
        }
        int i16 = this.f118171e;
        if (z16 && finderContactSearchIncludeFollowUI.f118068v == 2) {
            String strA = com.tencent.mm.ui.n2.a("wxid_wi_1d142z0zdj03");
            if (strA == null) {
                strA = "";
            }
            ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).Fa(finderContactSearchIncludeFollowUI.getContext(), "wxid_wi_1d142z0zdj03", 5, strA, new l(finderContactSearchIncludeFollowUI, wl2Var, i16));
        } else {
            finderContactSearchIncludeFollowUI.O6(wl2Var, i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
