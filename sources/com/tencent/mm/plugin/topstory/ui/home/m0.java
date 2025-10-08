package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class m0 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165058d;

    public m0(j jVar) {
        this.f165058d = jVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        try {
            com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165058d.f165011m;
            lVar.getClass();
            x3.h(new com.tencent.mm.plugin.topstory.ui.webview.m(lVar));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", e16, "", new Object[0]);
        }
    }
}
