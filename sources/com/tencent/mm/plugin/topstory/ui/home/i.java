package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class i implements com.tencent.xweb.e1 {
    public i(TopStoryHomeUI topStoryHomeUI) {
    }

    @Override // com.tencent.xweb.e1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUI", "onCoreInitFinished", null);
    }

    @Override // com.tencent.xweb.e1
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUI", "onCoreInitFailed", null);
    }
}
