package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f124179d;

    public f4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f124179d = finderColumnFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("notifyDataSetChanged position:");
        FinderColumnFrameLayout finderColumnFrameLayout = this.f124179d;
        sb6.append(finderColumnFrameLayout.f123131n);
        sb6.append(", lastPosition:");
        sb6.append(finderColumnFrameLayout.getLastSnappedPosition());
        com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", sb6.toString(), null);
        finderColumnFrameLayout.getColumnFeedSelectorAdapter().d(false);
    }
}
