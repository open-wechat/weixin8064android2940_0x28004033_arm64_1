package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class k implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f175733b;

    public k(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, ViewGroup viewGroup) {
        this.f175732a = mPVideoPlayFullScreenView;
        this.f175733b = viewGroup;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0) {
            if (this.f175732a.getVisibility() == 0) {
                this.f175733b.setSystemUiVisibility(5894);
            }
        }
    }
}
