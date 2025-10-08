package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public final class h0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ Activity f78250a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78251b;

    /* renamed from: c */
    public final /* synthetic */ int f78252c;

    /* renamed from: d */
    public final /* synthetic */ i0 f78253d;

    public h0(Activity activity, com.tencent.mm.plugin.appbrand.y yVar, int i16, i0 i0Var) {
        this.f78250a = activity;
        this.f78251b = yVar;
        this.f78252c = i16;
        this.f78253d = i0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ShareToConversationResult shareToConversationResult = (ShareToConversationResult) appBrandProxyUIProcessTask$ProcessResult;
        if (shareToConversationResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareFileMessage", "invoke, result is null", null);
            return;
        }
        p2 p2VarA = p2.f78312e.a(shareToConversationResult.f78199d);
        if (p2VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareFileMessage", "invoke, shareResult is null", null);
            p2VarA = p2.f78315h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "invoke, shareResult: " + p2VarA, null);
        int iOrdinal = p2VarA.ordinal();
        i0 i0Var = this.f78253d;
        int i16 = this.f78252c;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78251b;
        if (iOrdinal == 0) {
            Activity activity = this.f78250a;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.f_p), null, activity, null, null);
            yVar.a(i16, i0Var.o("ok"));
        } else if (iOrdinal == 1) {
            yVar.a(i16, i0Var.o("cancel"));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            yVar.a(i16, i0Var.o("fail"));
        }
    }
}
