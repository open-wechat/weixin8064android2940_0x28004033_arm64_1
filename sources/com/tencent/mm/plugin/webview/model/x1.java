package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public class x1 implements com.tencent.mm.model.gdpr.b {

    /* renamed from: a */
    public final /* synthetic */ h2 f173125a;

    /* renamed from: b */
    public final /* synthetic */ String f173126b;

    /* renamed from: c */
    public final /* synthetic */ int f173127c;

    /* renamed from: d */
    public final /* synthetic */ String f173128d;

    public x1(h2 h2Var, String str, int i16, String str2) {
        this.f173125a = h2Var;
        this.f173126b = str;
        this.f173127c = i16;
        this.f173128d = str2;
    }

    @Override // com.tencent.mm.model.gdpr.b
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", " MPGdprPolicyUtil.checkPolicy onPermissionReturn:%d", Integer.valueOf(i16));
        iv4.a.b(true, new w1(this, i16));
    }
}
