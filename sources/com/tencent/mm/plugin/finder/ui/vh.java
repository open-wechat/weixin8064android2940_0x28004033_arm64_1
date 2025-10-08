package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class vh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f122196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f122197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122198f;

    public vh(FinderLinearLayoutManager finderLinearLayoutManager, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader, FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f122196d = finderLinearLayoutManager;
        this.f122197e = finderFeedShareRelativeListLoader;
        this.f122198f = finderShareFeedRelUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLinearLayoutManager finderLinearLayoutManager = this.f122196d;
        int initPos = this.f122197e.getInitPos();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(initPos));
        Collections.reverse(arrayList);
        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initData$7$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initData$7$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        FinderShareFeedRelUI.m7(this.f122198f);
    }
}
