package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public final class s0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f78365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f78367c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f78368d;

    public s0(Activity activity, com.tencent.mm.plugin.appbrand.y yVar, int i16, x0 x0Var) {
        this.f78365a = activity;
        this.f78366b = yVar;
        this.f78367c = i16;
        this.f78368d = x0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ShareToConversationResult shareToConversationResult = (ShareToConversationResult) appBrandProxyUIProcessTask$ProcessResult;
        if (shareToConversationResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, result is null", null);
            return;
        }
        p2 p2VarA = p2.f78312e.a(shareToConversationResult.f78199d);
        if (p2VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, shareResult is null", null);
            p2VarA = p2.f78315h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, shareResult: " + p2VarA, null);
        int iOrdinal = p2VarA.ordinal();
        x0 x0Var = this.f78368d;
        int i16 = this.f78367c;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78366b;
        if (iOrdinal == 0) {
            Activity activity = this.f78365a;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            yVar.a(i16, x0Var.o("ok"));
        } else if (iOrdinal == 1) {
            yVar.a(i16, x0Var.o("cancel"));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            yVar.a(i16, x0Var.o("fail"));
        }
    }
}
