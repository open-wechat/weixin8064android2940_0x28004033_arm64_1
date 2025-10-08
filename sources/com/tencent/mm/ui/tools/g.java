package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes12.dex */
public class g implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197128d;

    public g(ActionBarSearchView actionBarSearchView) {
        this.f197128d = actionBarSearchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        ActionBarSearchView actionBarSearchView = this.f197128d;
        View.OnFocusChangeListener onFocusChangeListener = actionBarSearchView.f196750r;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
        actionBarSearchView.h(z16);
    }
}
