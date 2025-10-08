package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.plugin.webview.luggage.jsapi.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.GetImageBitmapToFileFinishedCallback;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class v0 implements GetImageBitmapToFileFinishedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f173302a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f173303b;

    public v0(w0 w0Var, String str) {
        this.f173302a = w0Var;
        this.f173303b = str;
    }

    @Override // com.tencent.xweb.GetImageBitmapToFileFinishedCallback
    public void onFinishImageBitmapToFile(int i16, String str, String str2, int i17, int i18, String str3) {
        m2.j("MicroMsg.WebViewPreviewImgHelper", "onFinishImageBitmapToFile result %d", Integer.valueOf(i16));
        if (x0.f173308c) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1059L, i16 == 0 ? 0L : 1L, 1L, false);
        }
        w0 w0Var = this.f173302a;
        if (i16 != 0) {
            if (w0Var != null) {
                ((o1) w0Var).a();
            }
        } else {
            ((HashMap) x0.f173309d).put(this.f173303b, str2);
            if (w0Var != null) {
                ((o1) w0Var).b();
            }
        }
    }
}
