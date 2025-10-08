package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CollapsibleTextView f125352d;

    /* renamed from: e */
    public final /* synthetic */ boolean f125353e;

    public y(CollapsibleTextView collapsibleTextView, boolean z16) {
        this.f125352d = collapsibleTextView;
        this.f125353e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CollapsibleTextView collapsibleTextView = this.f125352d;
        di5.p onExpandStateChangeListener = collapsibleTextView.getOnExpandStateChangeListener();
        if (onExpandStateChangeListener != null) {
            onExpandStateChangeListener.invoke(Boolean.valueOf(this.f125353e), Boolean.valueOf(collapsibleTextView.f123044q.getVisibility() == 0));
        }
    }
}
