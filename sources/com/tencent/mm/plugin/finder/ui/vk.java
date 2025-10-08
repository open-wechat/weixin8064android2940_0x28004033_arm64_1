package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class vk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f122201d;

    public vk(zk zkVar) {
        this.f122201d = zkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        View f200111x;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL2;
        View f200111x2;
        zk zkVar = this.f122201d;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = zkVar.f101373g;
        View viewFindViewById = null;
        View viewFindViewById2 = (r0Var == null || (refreshLoadMoreLayoutL2 = r0Var.l()) == null || (f200111x2 = refreshLoadMoreLayoutL2.getF200111x()) == null) ? null : f200111x2.findViewById(R.id.m6l);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onLoadMoreEnd$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onLoadMoreEnd$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.finder.feed.r0 r0Var2 = zkVar.f101373g;
        if (r0Var2 != null && (refreshLoadMoreLayoutL = r0Var2.l()) != null && (f200111x = refreshLoadMoreLayoutL.getF200111x()) != null) {
            viewFindViewById = f200111x.findViewById(R.id.ile);
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onLoadMoreEnd$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onLoadMoreEnd$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
