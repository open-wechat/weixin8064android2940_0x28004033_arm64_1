package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ResultReceiver f173507d;

    /* renamed from: e */
    public final /* synthetic */ WebViewStubTempUI f173508e;

    public p0(WebViewStubTempUI webViewStubTempUI, ResultReceiver resultReceiver) {
        this.f173508e = webViewStubTempUI;
        this.f173507d = resultReceiver;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f173507d.send(1, null);
        this.f173508e.finish();
    }
}
