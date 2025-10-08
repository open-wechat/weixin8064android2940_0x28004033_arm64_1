package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ResultReceiver f173504d;

    /* renamed from: e */
    public final /* synthetic */ WebViewStubTempUI f173505e;

    public o0(WebViewStubTempUI webViewStubTempUI, ResultReceiver resultReceiver) {
        this.f173505e = webViewStubTempUI;
        this.f173504d = resultReceiver;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f173504d.send(0, null);
        this.f173505e.finish();
    }
}
