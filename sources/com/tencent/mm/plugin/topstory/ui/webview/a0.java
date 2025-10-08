package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.sdk.platformtools.m2;
import tb0.r0;

/* loaded from: classes9.dex */
public class a0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f165202a;

    public a0(l lVar) {
        this.f165202a = lVar;
    }

    @Override // tb0.r0
    public void a(boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanPermission, dismiss", null);
        this.f165202a.q("notifyHaoKanPermission", false, true);
        ti4.k0.a(2L, 1L, 2L);
    }

    @Override // tb0.r0
    public void b() {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanPermission onPosition", null);
        this.f165202a.q("notifyHaoKanPermission", true, true);
        ti4.k0.a(1L, 1L, 2L);
    }
}
