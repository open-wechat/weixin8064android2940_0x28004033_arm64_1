package com.tencent.mm.plugin.finder.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class x6 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f125299e;

    public x6(FinderCommentFooter finderCommentFooter, di5.a aVar) {
        this.f125298d = finderCommentFooter;
        this.f125299e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f125298d.getSmileyPanel().removeOnLayoutChangeListener(this);
        this.f125299e.invoke();
    }
}
