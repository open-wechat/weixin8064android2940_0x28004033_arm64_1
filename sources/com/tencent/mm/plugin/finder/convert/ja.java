package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class ja implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98075d;

    public ja(c75.s0 s0Var) {
        this.f98075d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) this.f98075d.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.x();
        }
    }
}
