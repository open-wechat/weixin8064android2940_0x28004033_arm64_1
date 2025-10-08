package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.opensdk.modelbiz.WXGetA8Key;

/* loaded from: classes9.dex */
public class u1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f176737d;

    /* renamed from: e */
    public final /* synthetic */ SDKOAuthGetA8KeyUI f176738e;

    public u1(SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI, String str) {
        this.f176738e = sDKOAuthGetA8KeyUI;
        this.f176737d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = SDKOAuthGetA8KeyUI.f173635o;
        SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI = this.f176738e;
        sDKOAuthGetA8KeyUI.getClass();
        WXGetA8Key.Resp resp = new WXGetA8Key.Resp();
        resp.errStr = this.f176737d;
        resp.errCode = -1;
        sDKOAuthGetA8KeyUI.K6(resp, sDKOAuthGetA8KeyUI.f173639h);
        sDKOAuthGetA8KeyUI.finish();
    }
}
