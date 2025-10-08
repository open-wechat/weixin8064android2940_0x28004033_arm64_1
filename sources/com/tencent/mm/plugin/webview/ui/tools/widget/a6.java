package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class a6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l6 f176935d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f176936e;

    /* renamed from: f */
    public final /* synthetic */ gj4.m f176937f;

    public a6(l6 l6Var, Bundle bundle, gj4.m mVar) {
        this.f176935d = l6Var;
        this.f176936e = bundle;
        this.f176937f = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f176935d.f177221e.get();
            com.tencent.mm.plugin.webview.permission.v vVar = q0Var != null ? q0Var.Q : null;
            Bundle bundle = this.f176936e;
            boolean z16 = true;
            if (!(bundle != null && bundle.containsKey("jsapi_preverify_fun_list")) || vVar == null) {
                Object[] objArr = new Object[1];
                if (vVar == null) {
                    z16 = false;
                }
                objArr[0] = Boolean.valueOf(z16);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadWebViewStubCallback", "has JSAPI_CONTROL_BYTES wvPerm %b", objArr);
            } else {
                vVar.i(bundle);
            }
            gj4.m mVar = this.f176937f;
            if (mVar != null) {
                mVar.p();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadWebViewStubCallback", "stubCallback.callback(AC_ON_UPDATE_JSAPI_CONTROL_BYTES), exception:" + e16, null);
        }
    }
}
