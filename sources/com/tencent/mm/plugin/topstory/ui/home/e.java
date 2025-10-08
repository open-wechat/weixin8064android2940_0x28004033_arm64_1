package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryHomeAffinityUI f164976d;

    public e(TopStoryHomeAffinityUI topStoryHomeAffinityUI) {
        this.f164976d = topStoryHomeAffinityUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryHomeAffinityUI topStoryHomeAffinityUI = this.f164976d;
        if (topStoryHomeAffinityUI.isFinishing()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeAffinityUI", "kill self in background", null);
        topStoryHomeAffinityUI.finish();
    }
}
