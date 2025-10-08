package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class e70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f126205d;

    public e70(FinderTabUIC finderTabUIC) {
        this.f126205d = finderTabUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderTabUIC finderTabUIC = this.f126205d;
        finderTabUIC.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "onActionbarDoubleClick", null);
        po2.i iVarP3 = finderTabUIC.P3(finderTabUIC.O3());
        if (iVarP3 != null) {
            ((po2.y) finderTabUIC.S3()).c(finderTabUIC.getActivity(), iVarP3);
        }
    }
}
