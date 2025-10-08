package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class f0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e65.b f77370d;

    public f0(h0 h0Var, e65.b bVar) {
        this.f77370d = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f77370d.a(new Exception("cancel"));
    }
}
