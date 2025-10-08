package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class fd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorWithoutAffinityUI f104261d;

    public fd(FinderLiveVisitorWithoutAffinityUI finderLiveVisitorWithoutAffinityUI) {
        this.f104261d = finderLiveVisitorWithoutAffinityUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveVisitorWithoutAffinityUI finderLiveVisitorWithoutAffinityUI = this.f104261d;
        if (finderLiveVisitorWithoutAffinityUI.getIntent().getBooleanExtra("intent_key_ignore_back", false)) {
            ah0.z.a(np2.b.f313277b, "intent_key_ignore_back", false, null, null, false, false, null, 124, null);
            finderLiveVisitorWithoutAffinityUI.getIntent().removeExtra("intent_key_ignore_back");
        }
    }
}
