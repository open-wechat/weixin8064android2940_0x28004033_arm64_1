package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class a6 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f172227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f6 f172228b;

    public a6(String str, f6 f6Var) {
        this.f172227a = str;
        this.f172228b = f6Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaFileHelp", "on cdn finish,  is success : %s, mediaId : %s, local id is : %s, mediaUrl : %s", Boolean.valueOf(z16), str2, str, str3);
        if (x8.K0(str) || !str.equals(this.f172227a)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        ProgressDialog progressDialog = l6.f172353g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            l6.f172353g = null;
        }
        this.f172228b.a(z16, str2, str3);
    }
}
