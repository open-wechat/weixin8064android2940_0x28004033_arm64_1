package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class m implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f175740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175741e;

    public m(View view, MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175740d = view;
        this.f175741e = mPVideoPlayFullScreenView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        this.f175740d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        MPVideoPlayFullScreenView.b(this.f175741e);
    }
}
