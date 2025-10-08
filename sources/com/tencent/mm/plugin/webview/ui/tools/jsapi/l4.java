package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public class l4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175136g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JsapiPermissionWrapper f175137h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0 f175138i;

    public l4(y0 y0Var, String str, String str2, String str3, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        this.f175138i = y0Var;
        this.f175133d = str;
        this.f175134e = str2;
        this.f175135f = str3;
        this.f175136g = y2Var;
        this.f175137h = jsapiPermissionWrapper;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f175133d, 5, this.f175134e, this.f175135f, 3);
        this.f175138i.t5(this.f175136g, this.f175137h);
        dialogInterface.dismiss();
    }
}
