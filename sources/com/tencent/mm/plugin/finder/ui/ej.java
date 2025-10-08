package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class ej implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderWxConversationFragment f121431d;

    public ej(FinderWxConversationFragment finderWxConversationFragment) {
        this.f121431d = finderWxConversationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderWxConversationFragment.E;
        this.f121431d.b0().notifyItemChanged(0);
    }
}
