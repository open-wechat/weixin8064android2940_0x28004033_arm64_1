package com.tencent.mm.plugin.finder.search;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118233d;

    public e2(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118233d = finderFeedSearchUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f118233d.C1;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
