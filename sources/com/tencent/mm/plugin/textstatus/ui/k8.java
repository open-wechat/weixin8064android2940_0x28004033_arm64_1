package com.tencent.mm.plugin.textstatus.ui;

import android.app.ProgressDialog;

/* loaded from: classes7.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164117d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        ProgressDialog progressDialog = this.f164117d.R1;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
