package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;

/* loaded from: classes2.dex */
public final class jf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y1 f98092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pf f98093e;

    public jf(sf2.y1 y1Var, pf pfVar) {
        this.f98092d = y1Var;
        this.f98093e = pfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f98092d.f355682g.f355373a = -1;
        FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = this.f98093e.f98566r;
        if (finderHomeTabRedDotTipsBubbleView != null) {
            com.tencent.mm.plugin.finder.view.ma maVar = FinderHomeTabRedDotTipsBubbleView.f123358h;
            finderHomeTabRedDotTipsBubbleView.a(true);
        }
    }
}
