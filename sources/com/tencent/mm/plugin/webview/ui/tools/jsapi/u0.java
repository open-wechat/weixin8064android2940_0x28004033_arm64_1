package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes4.dex */
public final class u0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175317a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175318b;

    public u0(gj4.j jVar, gj4.y2 y2Var) {
        this.f175317a = jVar;
        this.f175318b = y2Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        String strConcat;
        String string;
        if (obj == null || (string = obj.toString()) == null || (strConcat = "fail ".concat(string)) == null) {
            strConcat = "fail";
        }
        this.f175317a.f247399d.c(this.f175318b.f247558c, "reportMiniProgramPageData:".concat(strConcat), null);
    }
}
