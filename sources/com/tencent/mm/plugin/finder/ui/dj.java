package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class dj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWxConversationFragment f121394d;

    public dj(FinderWxConversationFragment finderWxConversationFragment) {
        this.f121394d = finderWxConversationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderWxConversationFragment.E;
        this.f121394d.b0().notifyItemChanged(0);
    }
}
