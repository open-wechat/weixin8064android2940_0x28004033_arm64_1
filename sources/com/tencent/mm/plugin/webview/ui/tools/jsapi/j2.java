package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class j2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f175079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f175080b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175081c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175084f;

    public j2(y0 y0Var, ProgressDialog progressDialog, com.tencent.mm.pluginsdk.model.app.m mVar, String str, String str2, gj4.y2 y2Var) {
        this.f175084f = y0Var;
        this.f175079a = progressDialog;
        this.f175080b = mVar;
        this.f175081c = str;
        this.f175082d = str2;
        this.f175083e = y2Var;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        ProgressDialog progressDialog = this.f175079a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f175084f.R5(this.f175080b, "", this.f175081c, this.f175082d, null, null, null, null);
        y0 y0Var = this.f175084f;
        gj4.y2 y2Var = this.f175083e;
        y0Var.j5(y2Var, "send_service_app_msg:ok", null);
        y0Var.o5(y2Var);
    }
}
