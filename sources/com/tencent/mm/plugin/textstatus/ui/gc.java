package com.tencent.mm.plugin.textstatus.ui;

import android.widget.PopupWindow;

/* loaded from: classes10.dex */
public final class gc implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusLikeListFragment f164003d;

    public gc(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f164003d = textStatusLikeListFragment;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f164003d.f163715v = -1;
    }
}
