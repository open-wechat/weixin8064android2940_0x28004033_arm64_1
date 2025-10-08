package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f177428d;

    /* renamed from: e */
    public final /* synthetic */ o3 f177429e;

    public x2(o3 o3Var, Bundle bundle) {
        this.f177429e = o3Var;
        this.f177428d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        Bundle bundle = this.f177428d;
        boolean zContainsKey = bundle.containsKey("jsapi_preverify_fun_list");
        o3 o3Var = this.f177429e;
        if (!zContainsKey || (vVar = o3Var.f177313f.f177372e) == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(o3Var.f177313f.f177372e != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "has JSAPI_CONTROL_BYTES wvPerm %b", objArr);
        } else {
            vVar.i(bundle);
        }
        gj4.m mVar = o3Var.f177313f.f177374g;
        if (mVar != null) {
            mVar.p();
        }
    }
}
