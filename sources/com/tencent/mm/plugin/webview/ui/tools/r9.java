package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes6.dex */
public class r9 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ Bundle f176673d;

    /* renamed from: e */
    public final /* synthetic */ n7 f176674e;

    public r9(n7 n7Var, Bundle bundle) {
        this.f176674e = n7Var;
        this.f176673d = bundle;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n7 n7Var = this.f176674e;
        Bundle bundle = this.f176673d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewStubCallbackAIDLStub", "WebViewUITipsDialogCancel", null);
        try {
            bundle.putInt("WebViewShare_BinderID", ((WebViewUI) n7Var.f175795e.get()).h7());
            ((WebViewUI) n7Var.f175795e.get()).B1.f1(111, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewStubCallbackAIDLStub", "hide dialog err %s", e16.getMessage());
        }
    }
}
