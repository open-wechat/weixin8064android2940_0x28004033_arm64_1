package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class xe implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFansClubTagWidget f113630d;

    public xe(FinderLiveFansClubTagWidget finderLiveFansClubTagWidget) {
        this.f113630d = finderLiveFansClubTagWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md2.j4 j4Var = md2.j4.f304079a;
        FinderLiveFansClubTagWidget finderLiveFansClubTagWidget = this.f113630d;
        md2.j4.k(j4Var, finderLiveFansClubTagWidget.getTagTv(), finderLiveFansClubTagWidget.getTagTv().getMeasuredWidth(), 0, 0L, new ve(finderLiveFansClubTagWidget), 8, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansClubTagWidget", "showTag reset tag!", null);
        finderLiveFansClubTagWidget.post(new we(finderLiveFansClubTagWidget));
    }
}
