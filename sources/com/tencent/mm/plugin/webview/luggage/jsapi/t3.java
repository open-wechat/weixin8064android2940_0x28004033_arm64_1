package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class t3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f172430d;

    public t3(v3 v3Var, q5 q5Var) {
        this.f172430d = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f172430d.a("fail_network_not_wifi", null);
    }
}
