package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class cn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI34 f104019d;

    public cn(OccupyFinderUI34 occupyFinderUI34) {
        this.f104019d = occupyFinderUI34;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OccupyFinderUI34 occupyFinderUI34 = this.f104019d;
        occupyFinderUI34.finish();
        occupyFinderUI34.T6(-2, "");
    }
}
