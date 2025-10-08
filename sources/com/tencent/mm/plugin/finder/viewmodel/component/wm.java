package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class wm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f128209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f128210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pn f128211f;

    public wm(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader, FinderLinearLayoutManager finderLinearLayoutManager, pn pnVar) {
        this.f128209d = finderFeedShareRelativeListLoader;
        this.f128210e = finderLinearLayoutManager;
        this.f128211f = pnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer rawInitPos = this.f128209d.getRawInitPos();
        int iIntValue = rawInitPos != null ? rawInitPos.intValue() : -1;
        if (iIntValue >= 0) {
            FinderLinearLayoutManager finderLinearLayoutManager = this.f128210e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC$attach$1$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC$attach$1$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            pn pnVar = this.f128211f;
            pnVar.getClass();
            WxRecyclerAdapter wxRecyclerAdapter = pnVar.f127438r;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemChanged(iIntValue + wxRecyclerAdapter.X());
            } else {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
        }
    }
}
