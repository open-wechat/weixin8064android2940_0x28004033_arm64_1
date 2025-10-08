package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class di implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ei f106387d;

    public di(ei eiVar) {
        this.f106387d = eiVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f106387d.f106522p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ei eiVar = this.f106387d;
        eiVar.f106530x = null;
        i.a1(eiVar, eiVar.f106522p, eiVar.f106523q, false, 4, null);
    }
}
