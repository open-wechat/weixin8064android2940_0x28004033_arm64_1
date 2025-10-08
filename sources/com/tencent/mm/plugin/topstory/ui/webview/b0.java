package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.sdk.platformtools.m2;
import tb0.r0;

/* loaded from: classes9.dex */
public class b0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f165203a;

    public b0(l lVar) {
        this.f165203a = lVar;
    }

    @Override // tb0.r0
    public void a(boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanCommentPermission, dismiss.", null);
        this.f165203a.q("notifyHaoKanCommentPermission", false, true);
        ti4.k0.a(2L, 2L, 2L);
    }

    @Override // tb0.r0
    public void b() {
        this.f165203a.q("notifyHaoKanCommentPermission", true, true);
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanCommentPermission, onPosition.", null);
        ti4.k0.a(1L, 2L, 2L);
    }
}
