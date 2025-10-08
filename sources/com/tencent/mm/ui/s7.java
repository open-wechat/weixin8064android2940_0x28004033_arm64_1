package com.tencent.mm.ui;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public class s7 implements nt0.y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f196584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f196585b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSAPIUploadLogHelperUI f196586c;

    public s7(JSAPIUploadLogHelperUI jSAPIUploadLogHelperUI, int i16, ProgressDialog progressDialog) {
        this.f196586c = jSAPIUploadLogHelperUI;
        this.f196584a = i16;
        this.f196585b = progressDialog;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        synchronized (JSAPIUploadLogHelperUI.f185227g) {
            JSAPIUploadLogHelperUI.f185226f = true;
        }
        q7 q7Var = new q7(this);
        nt0.n8.e().k();
        com.tencent.mm.sdk.platformtools.m2.b();
        com.tencent.mm.app.z2.d(new int[]{this.f196584a}, rg0.j1.a(), rg0.j1.a() ? rg0.j1.b().h() : 0, 0, 24, null, "", "", new r7(this, q7Var));
    }
}
