package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f172726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f172727e;

    public a2(b2 b2Var, int i16) {
        this.f172727e = b2Var;
        this.f172726d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f172726d;
        vk4.b bVar = vk4.b.INSTANCE;
        b2 b2Var = this.f172727e;
        if (i16 == 1) {
            ((com.tencent.mm.plugin.webview.core.n2) b2Var.f172753b.f172767c).d();
            c2 c2Var = b2Var.f172753b;
            String str = c2Var.f172766b;
            bVar.a(str == null ? "" : str, g2.f172853a, 0, 1, 0, 1, c2Var.f172768d);
        } else {
            c2 c2Var2 = b2Var.f172753b;
            String str2 = c2Var2.f172766b;
            bVar.a(str2 == null ? "" : str2, g2.f172853a, 1, 1, 0, 1, c2Var2.f172768d);
            c2 c2Var3 = b2Var.f172753b;
            Bundle bundle = c2Var3.f172769e;
            Bundle bundle2 = b2Var.f172752a;
            h2 h2Var = c2Var3.f172767c;
            com.tencent.mm.plugin.webview.stub.v0 v0Var = c2Var3.f172770f;
            q1 q1Var = c2Var3.f172771g;
            int i17 = c2Var3.f172772h;
            Context context = c2Var3.f172765a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "doAcceptLogic", null);
            if (bundle.getBoolean("is_call_server_when_confirm")) {
                g2.a(v0Var, bundle.getString("oauth_url"), 1, (ArrayList) bundle2.getSerializable("key_scope"), q1Var, true, i17, h2Var, context);
            } else {
                String string = bundle.getString("redirect_url");
                ((com.tencent.mm.plugin.webview.core.n2) h2Var).b(string, 9);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "doAcceptLogic redirectUrl: %s", string);
            }
        }
        bVar.b(2, (int) (System.currentTimeMillis() - g2.f172854b), b2Var.f172753b.f172768d);
    }
}
