package com.tencent.mm.plugin.topstory.ui.home;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f165130d;

    /* renamed from: e */
    public final /* synthetic */ z0 f165131e;

    public y0(z0 z0Var, int i16) {
        this.f165131e = z0Var;
        this.f165130d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = this.f165131e;
        j jVar = z0Var.f165139d;
        int i16 = jVar.I;
        if (this.f165130d == i16) {
            ((c1) ((ArrayList) jVar.H).get(i16)).f164962c.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onPageScrollStateChanged hide fakeIv " + z0Var.f165139d.I, null);
        }
    }
}
