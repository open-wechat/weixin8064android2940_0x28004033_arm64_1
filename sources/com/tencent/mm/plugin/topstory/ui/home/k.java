package com.tencent.mm.plugin.topstory.ui.home;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f165041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f165042e;

    public k(j jVar, int i16) {
        this.f165042e = jVar;
        this.f165041d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f165042e;
        int i16 = jVar.I;
        if (this.f165041d == i16) {
            ((c1) ((ArrayList) jVar.H).get(i16)).f164962c.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onH5RenderFinished hide fakeIv " + jVar.I, null);
        }
    }
}
