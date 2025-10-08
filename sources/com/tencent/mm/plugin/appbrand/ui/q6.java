package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes7.dex */
public class q6 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f84732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessShareMessageProxyUI f84733f;

    public q6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI, String str, View view) {
        this.f84733f = appBrandProcessShareMessageProxyUI;
        this.f84731d = str;
        this.f84732e = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        vt0.n0 n0Var = (vt0.n0) bv4.n0.c(vt0.n0.class);
        ((yb1.j) n0Var).ya(this.f84731d, this.f84732e);
        this.f84733f.finish();
    }
}
