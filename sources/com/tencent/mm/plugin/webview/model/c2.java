package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.widget.r6;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c2 implements r6 {

    /* renamed from: a */
    public final /* synthetic */ Context f172765a;

    /* renamed from: b */
    public final /* synthetic */ String f172766b;

    /* renamed from: c */
    public final /* synthetic */ h2 f172767c;

    /* renamed from: d */
    public final /* synthetic */ int f172768d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f172769e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.stub.v0 f172770f;

    /* renamed from: g */
    public final /* synthetic */ q1 f172771g;

    /* renamed from: h */
    public final /* synthetic */ int f172772h;

    public c2(Context context, String str, h2 h2Var, int i16, Bundle bundle, com.tencent.mm.plugin.webview.stub.v0 v0Var, q1 q1Var, int i17) {
        this.f172765a = context;
        this.f172766b = str;
        this.f172767c = h2Var;
        this.f172768d = i16;
        this.f172769e = bundle;
        this.f172770f = v0Var;
        this.f172771g = q1Var;
        this.f172772h = i17;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r6
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "WebAuthorizeDialog#onRevMsg resultCode %d", Integer.valueOf(i16));
        String str = this.f172766b;
        if (i16 == 1) {
            ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).aa(this.f172765a, com.tencent.mm.model.gdpr.a.OPENSDK, str, new b2(this, bundle));
            return;
        }
        if (i16 != 2 && i16 != 3) {
            ((com.tencent.mm.plugin.webview.core.n2) this.f172767c).d();
            return;
        }
        h2 h2Var = this.f172767c;
        com.tencent.mm.plugin.webview.stub.v0 v0Var = this.f172770f;
        q1 q1Var = this.f172771g;
        int i17 = this.f172772h;
        Context context = this.f172765a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "doRejectLogic", null);
        g2.a(v0Var, this.f172769e.getString("oauth_url"), 2, bundle == null ? new ArrayList() : (ArrayList) bundle.getSerializable("key_scope"), q1Var, false, i17, h2Var, context);
        ((com.tencent.mm.plugin.webview.core.n2) h2Var).d();
        vk4.b bVar = vk4.b.INSTANCE;
        if (str == null) {
            str = "";
        }
        bVar.a(str, g2.f172853a, 0, 1, 0, 1, this.f172768d);
        bVar.b(2, (int) (System.currentTimeMillis() - g2.f172854b), this.f172768d);
    }
}
