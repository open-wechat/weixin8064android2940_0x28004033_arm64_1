package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderConversationFragment f122057d;

    public s2(FinderConversationFragment finderConversationFragment) {
        this.f122057d = finderConversationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderConversationFragment.I;
        this.f122057d.b0().notifyItemChanged(0);
    }
}
