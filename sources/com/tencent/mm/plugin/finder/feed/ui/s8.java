package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.wk5;

/* loaded from: classes7.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBizSearchUI f104716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(FinderLiveBizSearchUI finderLiveBizSearchUI) {
        super(3);
        this.f104716d = finderLiveBizSearchUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        wk5 resp = (wk5) obj3;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderLiveBizSearchUI finderLiveBizSearchUI = this.f104716d;
        View view = finderLiveBizSearchUI.f103553x;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinkedList list = resp.getList(0);
        kotlin.jvm.internal.o.f(list, "getList(...)");
        od2.z1 z1Var = finderLiveBizSearchUI.f103554y;
        z1Var.getClass();
        z1Var.f318746d = list;
        z1Var.notifyDataSetChanged();
        if (iIntValue != 0 || iIntValue2 != 0) {
            View view2 = finderLiveBizSearchUI.f103552w;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = finderLiveBizSearchUI.f103551v;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (resp.getList(0).isEmpty()) {
            View view4 = finderLiveBizSearchUI.f103551v;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = finderLiveBizSearchUI.f103552w;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view6 = finderLiveBizSearchUI.f103551v;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = finderLiveBizSearchUI.f103552w;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizSearchUI$search$1", "invoke", "(IILcom/tencent/mm/protocal/protobuf/SearchScreenCastAppMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
