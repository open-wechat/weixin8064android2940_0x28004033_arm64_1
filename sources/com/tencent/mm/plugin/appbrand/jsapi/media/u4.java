package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class u4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f77234d;

    public u4(x4 x4Var) {
        this.f77234d = x4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        x4 x4Var = this.f77234d;
        x4Var.f77280d.f76840d = 0;
        x4Var.finishProcess(x4Var.f77280d);
    }
}
