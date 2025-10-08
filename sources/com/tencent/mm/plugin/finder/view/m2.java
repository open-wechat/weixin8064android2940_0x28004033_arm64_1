package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBaseMediaBanner f124604d;

    public m2(FinderBaseMediaBanner finderBaseMediaBanner) {
        this.f124604d = finderBaseMediaBanner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f124604d.f123093m;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
