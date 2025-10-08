package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryHomeUI f164996d;

    public h(TopStoryHomeUI topStoryHomeUI) {
        this.f164996d = topStoryHomeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUI", " finish", null);
        super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
    }
}
