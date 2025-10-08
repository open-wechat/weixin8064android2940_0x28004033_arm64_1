package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes6.dex */
public class v implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165108d;

    public v(j jVar) {
        this.f165108d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "goodLookTab1Observer invoke() called with: result = [" + aVar + "]", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (aVar != null) {
            j.b(this.f165108d, aVar, "K1k.Tab1");
        }
        return f0Var;
    }
}
