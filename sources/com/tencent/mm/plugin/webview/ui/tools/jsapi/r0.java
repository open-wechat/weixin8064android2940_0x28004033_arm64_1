package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public final class r0 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175241b;

    public r0(gj4.j jVar, gj4.y2 y2Var) {
        this.f175240a = jVar;
        this.f175241b = y2Var;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        String str = (String) obj;
        gj4.g gVar = this.f175240a.f247399d;
        String str2 = this.f175241b.f247558c;
        if (str == null) {
            str = "";
        }
        gVar.c(str2, "rebaseWxappPubLibAndRestart:".concat(str), null);
        return Boolean.TRUE;
    }
}
