package com.tencent.mm.plugin.finder.uniComments;

import android.view.View;

/* loaded from: classes3.dex */
public final class h4 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UniCommentFooter f122482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f122483e;

    public h4(UniCommentFooter uniCommentFooter, di5.a aVar) {
        this.f122482d = uniCommentFooter;
        this.f122483e = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f122482d.getSmileyPanel().removeOnLayoutChangeListener(this);
        this.f122483e.invoke();
    }
}
