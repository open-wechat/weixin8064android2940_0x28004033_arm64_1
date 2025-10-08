package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public class y4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gl.p3 f175478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175480f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175481g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JsapiPermissionWrapper f175482h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0 f175483i;

    public y4(y0 y0Var, gl.p3 p3Var, String str, String str2, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        this.f175483i = y0Var;
        this.f175478d = p3Var;
        this.f175479e = str;
        this.f175480f = str2;
        this.f175481g = y2Var;
        this.f175482h = jsapiPermissionWrapper;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f175478d.field_appId, 5, this.f175479e, this.f175480f, 3);
        this.f175483i.P5(this.f175481g, this.f175482h);
        dialogInterface.dismiss();
    }
}
