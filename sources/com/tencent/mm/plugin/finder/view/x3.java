package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f125294d;

    public x3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f125294d = finderCollapsibleTextView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        FinderCollapsibleTextView finderCollapsibleTextView = this.f125294d;
        finderCollapsibleTextView.g(finderCollapsibleTextView.isCollapse);
    }
}
