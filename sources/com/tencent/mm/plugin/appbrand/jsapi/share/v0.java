package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class v0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f78403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f78405f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f78406g;

    public v0(x0 x0Var, com.tencent.mm.plugin.appbrand.y yVar, int i16, Activity activity) {
        this.f78403d = x0Var;
        this.f78404e = yVar;
        this.f78405f = i16;
        this.f78406g = activity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        x0 x0Var = this.f78403d;
        if (i16 != x0Var.f78429g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, requestCode: %d is not match", Integer.valueOf(i16));
            return;
        }
        int i18 = this.f78405f;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78404e;
        if (i17 == -1) {
            Activity activity = this.f78406g;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            yVar.a(i18, x0Var.o("ok"));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, resultCode is not RESULT_OK: " + i17, null);
            yVar.a(i18, x0Var.o("cancel"));
        }
    }
}
