package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class vq implements com.tencent.mm.plugin.finder.ui.at.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f108766a;

    public vq(nr nrVar) {
        this.f108766a = nrVar;
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.a
    public void a(String displayName, String username) {
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(username, "username");
        nr nrVar = this.f108766a;
        nrVar.f107620s1 = username;
        nr.y1(nrVar, username, displayName);
    }
}
