package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public final class y7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164460d;

    public y7(TextStatusEditActivity textStatusEditActivity) {
        this.f164460d = textStatusEditActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextStatusEditActivity textStatusEditActivity = this.f164460d;
        textStatusEditActivity.Z6().post(new x7(textStatusEditActivity));
        textStatusEditActivity.Z6().getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
