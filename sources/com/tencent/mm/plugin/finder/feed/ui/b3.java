package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFloatBallDetailLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f103954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFloatBallDetailLoader f103955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFloatBallDetailUI f103956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f103957g;

    public b3(FinderLinearLayoutManager finderLinearLayoutManager, FinderFloatBallDetailLoader finderFloatBallDetailLoader, FinderFloatBallDetailUI finderFloatBallDetailUI, RecyclerView recyclerView) {
        this.f103954d = finderLinearLayoutManager;
        this.f103955e = finderFloatBallDetailLoader;
        this.f103956f = finderFloatBallDetailUI;
        this.f103957g = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLinearLayoutManager finderLinearLayoutManager = this.f103954d;
        int initPos = this.f103955e.getInitPos();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(initPos));
        Collections.reverse(arrayList);
        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFloatBallDetailUI$initOnCreate$1$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderFloatBallDetailUI$initOnCreate$1$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        long longExtra = this.f103956f.getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        if (longExtra > 0) {
            ah0.v.T(0L, new a3(this.f103954d, this.f103957g, this.f103956f, longExtra));
        }
    }
}
