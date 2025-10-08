package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class g1 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f177061a;

    public g1(m1 m1Var) {
        this.f177061a = m1Var;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HalfScreenWebView", "%s udr check fail. resource name: %s, version: %d, errNo: %d, errCode: %d", projectId, str, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        this.f177061a.O(((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_aea21419", "WebViewHostShowRuleJson"));
    }
}
