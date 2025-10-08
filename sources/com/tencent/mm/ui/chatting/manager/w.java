package com.tencent.mm.ui.chatting.manager;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public final class w implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f189753e;

    public w(String str, Context context) {
        this.f189752d = str;
        this.f189753e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        String str = this.f189752d;
        intent.putExtra("rawUrl", str);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(this.f189753e, "webview", ".ui.tools.WebViewUI", intent, null);
        g0.INSTANCE.c(17509, 1, str);
    }
}
