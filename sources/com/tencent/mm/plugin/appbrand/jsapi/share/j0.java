package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public class j0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f78265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f78266b;

    public j0(n0 n0Var, Activity activity) {
        this.f78266b = n0Var;
        this.f78265a = activity;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ShareToConversationResult shareToConversationResult = (ShareToConversationResult) appBrandProxyUIProcessTask$ProcessResult;
        if (shareToConversationResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, result is null", null);
            return;
        }
        p2 p2VarA = p2.f78312e.a(shareToConversationResult.f78199d);
        if (p2VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, shareResult is null", null);
            p2VarA = p2.f78315h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, shareResult: " + p2VarA, null);
        int iOrdinal = p2VarA.ordinal();
        n0 n0Var = this.f78266b;
        if (iOrdinal == 0) {
            Activity activity = this.f78265a;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("ok"));
            return;
        }
        if (iOrdinal == 1) {
            n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("cancel"));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("fail"));
        }
    }
}
