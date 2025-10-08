package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;

/* loaded from: classes3.dex */
public final class h1 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122479d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f122480e;

    public h1(TextStatusCommentFooter textStatusCommentFooter, di5.a aVar) {
        this.f122479d = textStatusCommentFooter;
        this.f122480e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f122479d.getSmileyPanel().removeOnLayoutChangeListener(this);
        this.f122480e.invoke();
    }
}
