package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b3 f173146f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a3 f173147g;

    public y2(int i16, String str, b3 b3Var, a3 a3Var) {
        this.f173144d = i16;
        this.f173145e = str;
        this.f173146f = b3Var;
        this.f173147g = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        String str = this.f173145e;
        String str2 = "";
        vk4.b bVar = vk4.b.INSTANCE;
        if (this.f173144d == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.sendResult] MPGdprPolicyUtil.checkPolicy DENY", null);
            bVar.a(str == null ? "" : str, g2.f172853a, 0, 1, 0, 1, 0);
            b3.a(this.f173146f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.sendResult] MPGdprPolicyUtil.checkPolicy PROCEED", null);
            bVar.a(str == null ? "" : str, g2.f172853a, 1, 1, 0, 1, 0);
            a3 a3Var = this.f173147g;
            Bundle bundle = a3Var.f172732e;
            boolean z16 = bundle != null ? bundle.getBoolean("is_call_server_when_confirm") : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthQueue.accept] isCallServerWhenConfirm = " + z16, null);
            if (z16) {
                a3Var.a(1);
            } else {
                Bundle bundle2 = a3Var.f172732e;
                if (bundle2 != null && (string = bundle2.getString("redirect_url")) != null) {
                    str2 = string;
                }
                b3.b(a3Var.f172737j, str2);
            }
        }
        bVar.b(2, (int) (System.currentTimeMillis() - g2.f172854b), 0);
    }
}
