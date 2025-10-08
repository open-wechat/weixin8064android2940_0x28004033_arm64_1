package com.tencent.mm.plugin.webview.model;

import android.content.DialogInterface;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class j3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SendAuth.Options f172924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f3 f172925f;

    public j3(f3 f3Var, String str, SendAuth.Options options) {
        this.f172925f = f3Var;
        this.f172923d = str;
        this.f172924e = options;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f3 f3Var = this.f172925f;
        if (f3Var.f172841g) {
            return;
        }
        String strK = f3Var.k(f3Var.f172836b);
        if (x8.K0(strK)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOauthUtil", "dealWithError pkg nil", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("dealWithError:");
        String str = this.f172923d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOauthUtil", sb6.toString(), null);
        SendAuth.Resp resp = new SendAuth.Resp();
        resp.transaction = f3Var.f172838d;
        resp.errCode = -1;
        resp.errStr = str;
        resp.state = f3Var.f172839e;
        resp.lang = "zh_CN";
        resp.country = "";
        f3Var.h(strK, resp, this.f172924e);
    }
}
