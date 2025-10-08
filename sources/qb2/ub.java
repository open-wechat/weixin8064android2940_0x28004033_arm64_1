package qb2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;

/* loaded from: classes.dex */
public final class ub implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final ub f335002d = new ub();

    @Override // java.lang.Runnable
    public final void run() {
        nc ncVar = nc.f334681a;
        FinderLiveMiniView finderLiveMiniView = nc.f334691f.f354897a;
        if (finderLiveMiniView != null) {
            finderLiveMiniView.performClick();
        }
    }
}
