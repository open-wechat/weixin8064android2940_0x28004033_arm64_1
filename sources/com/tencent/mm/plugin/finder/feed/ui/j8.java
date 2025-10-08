package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ec3;

/* loaded from: classes7.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(FinderLiveBizListUI finderLiveBizListUI) {
        super(3);
        this.f104444d = finderLiveBizListUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ec3 resp = (ec3) obj3;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderLiveBizListUI finderLiveBizListUI = this.f104444d;
        View view = finderLiveBizListUI.f103542v;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$requestList$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/GetProfileScreenCastResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$requestList$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/GetProfileScreenCastResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (iIntValue == 0 && iIntValue2 == 0) {
            LinkedList list = resp.getList(0);
            kotlin.jvm.internal.o.f(list, "getList(...)");
            od2.z1 z1Var = finderLiveBizListUI.f103543w;
            z1Var.getClass();
            z1Var.f318746d = list;
            z1Var.notifyDataSetChanged();
        } else {
            View view2 = finderLiveBizListUI.f103541u;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$requestList$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/GetProfileScreenCastResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI$requestList$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/GetProfileScreenCastResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
