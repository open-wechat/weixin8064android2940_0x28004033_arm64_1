package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class nf implements y45.e1 {

    /* renamed from: a */
    public final /* synthetic */ FinderPostFooter f124678a;

    public nf(FinderPostFooter finderPostFooter) {
        this.f124678a = finderPostFooter;
    }

    @Override // y45.e1
    public final void a() {
        di5.a backClickListener = this.f124678a.getBackClickListener();
        if (backClickListener != null) {
            backClickListener.invoke();
        }
    }
}
