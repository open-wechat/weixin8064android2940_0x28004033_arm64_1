package com.tencent.mm.plugin.fts.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class g0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129756d;

    public g0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129756d = fTSBaseMainUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        this.f129756d.getStateCenter().v(new os2.d(z16));
    }
}
