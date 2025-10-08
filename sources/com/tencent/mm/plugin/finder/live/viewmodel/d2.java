package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.cy2;

/* loaded from: classes7.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e2 f110567d;

    /* renamed from: e */
    public final /* synthetic */ int f110568e;

    /* renamed from: f */
    public final /* synthetic */ int f110569f;

    /* renamed from: g */
    public final /* synthetic */ int f110570g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(e2 e2Var, int i16, int i17, int i18) {
        super(0);
        this.f110567d = e2Var;
        this.f110568e = i16;
        this.f110569f = i17;
        this.f110570g = i18;
    }

    @Override // di5.a
    public Object invoke() {
        e2 e2Var = this.f110567d;
        WxRefreshLayout wxRefreshLayout = e2Var.f110605g;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.f(this.f110568e == 0);
        }
        View view = e2Var.f110611p;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ArrayList arrayList2 = e2Var.f110616u;
        boolean zIsEmpty = arrayList2.isEmpty();
        od2.f fVar = e2Var.f110617v;
        if (zIsEmpty) {
            TextView textView = e2Var.f110610o;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view2 = e2Var.f110607i;
            if (view2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            TextView textView2 = e2Var.f110610o;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View view3 = e2Var.f110607i;
            if (view3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$onSceneEnd$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            String query = e2Var.f110613r;
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList5.add(new qd2.k((cy2) it.next()));
            }
            fVar.getClass();
            kotlin.jvm.internal.o.g(query, "query");
            ArrayList arrayList6 = fVar.f318105d;
            arrayList6.clear();
            arrayList6.addAll(arrayList5);
            fVar.f318107f = query;
        }
        int i16 = this.f110569f;
        if (i16 == 0) {
            fVar.notifyDataSetChanged();
        } else {
            int i17 = this.f110570g;
            if (i16 < i17) {
                fVar.notifyItemRangeInserted(i16, i17 - i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
