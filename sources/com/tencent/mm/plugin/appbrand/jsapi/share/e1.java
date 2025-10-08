package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public final class e1 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ Activity f78233a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78234b;

    /* renamed from: c */
    public final /* synthetic */ int f78235c;

    /* renamed from: d */
    public final /* synthetic */ f1 f78236d;

    public e1(Activity activity, com.tencent.mm.plugin.appbrand.y yVar, int i16, f1 f1Var) {
        this.f78233a = activity;
        this.f78234b = yVar;
        this.f78235c = i16;
        this.f78236d = f1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ShareToConversationResult shareToConversationResult = (ShareToConversationResult) appBrandProxyUIProcessTask$ProcessResult;
        if (shareToConversationResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, result is null", null);
            return;
        }
        p2 p2VarA = p2.f78312e.a(shareToConversationResult.f78199d);
        if (p2VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, shareResult is null", null);
            p2VarA = p2.f78315h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, shareResult: " + p2VarA, null);
        int iOrdinal = p2VarA.ordinal();
        f1 f1Var = this.f78236d;
        int i16 = this.f78235c;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78234b;
        if (iOrdinal == 0) {
            Activity activity = this.f78233a;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.f_p), null, activity, null, null);
            yVar.a(i16, f1Var.o("ok"));
        } else if (iOrdinal == 1) {
            yVar.a(i16, f1Var.o("cancel"));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            yVar.a(i16, f1Var.o("fail"));
        }
    }
}
