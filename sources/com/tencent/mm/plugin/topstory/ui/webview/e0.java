package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class e0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f165212d;

    public e0(l lVar) {
        this.f165212d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "redDotObserver invoke() called with: result = [" + aVar + "]", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (aVar != null && aVar.f99559c != null) {
            this.f165212d.w(aVar.f99561e);
        }
        return f0Var;
    }
}
