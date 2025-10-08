package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class c3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f188840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp.b f188841e;

    public c3(View view, dp.b bVar) {
        this.f188840d = view;
        this.f188841e = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = this.f188840d;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        FrameLayout frameLayout = this.f188841e.f215211b;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = view.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        return true;
    }
}
