package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class b2 implements com.tencent.mm.model.gdpr.b {

    /* renamed from: a */
    public final /* synthetic */ Bundle f172752a;

    /* renamed from: b */
    public final /* synthetic */ c2 f172753b;

    public b2(c2 c2Var, Bundle bundle) {
        this.f172753b = c2Var;
        this.f172752a = bundle;
    }

    @Override // com.tencent.mm.model.gdpr.b
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", " MPGdprPolicyUtil.checkPolicy onPermissionReturn:%d", Integer.valueOf(i16));
        iv4.a.b(true, new a2(this, i16));
    }
}
