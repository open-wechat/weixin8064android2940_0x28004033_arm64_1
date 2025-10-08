package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public class hc implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tl.a f195702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f195703e;

    public hc(tl.a aVar, Context context) {
        this.f195702d = aVar;
        this.f195703e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder(this.f195702d.f365351a);
        sb6.append("&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.d());
        intent.putExtra("rawUrl", sb6.toString());
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(this.f195703e, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
