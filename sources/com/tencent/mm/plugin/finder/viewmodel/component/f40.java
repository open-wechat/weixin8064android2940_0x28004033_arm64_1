package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes2.dex */
public final class f40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f126306d;

    public f40(View view) {
        this.f126306d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f126306d.performClick();
    }
}
