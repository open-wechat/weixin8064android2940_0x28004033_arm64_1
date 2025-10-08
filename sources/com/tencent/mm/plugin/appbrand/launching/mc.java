package com.tencent.mm.plugin.appbrand.launching;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class mc implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.a5 f79915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f79916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f79917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oc f79918g;

    public mc(oc ocVar, com.tencent.mm.plugin.appbrand.service.a5 a5Var, String str, String str2) {
        this.f79918g = ocVar;
        this.f79915d = a5Var;
        this.f79916e = str;
        this.f79917f = str2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk, user canceled", null);
        this.f79918g.f79992d = true;
        this.f79915d.e();
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.b(null, this.f79916e, null, this.f79917f, -2);
    }
}
