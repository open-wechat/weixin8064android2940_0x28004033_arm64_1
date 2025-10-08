package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes3.dex */
public final class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f121845d;

    /* renamed from: e */
    public final /* synthetic */ FinderCropAvatarUI f121846e;

    public n4(View view, FinderCropAvatarUI finderCropAvatarUI) {
        this.f121845d = view;
        this.f121846e = finderCropAvatarUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f121845d.setPadding(0, 0, 0, com.tencent.mm.ui.nk.c(this.f121846e.getContext()));
    }
}
