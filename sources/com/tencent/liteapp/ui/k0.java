package com.tencent.liteapp.ui;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class k0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27718a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, Looper looper) {
        super(looper);
        this.f27718a = wxaLiteAppTransparentUI;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws JSONException {
        int i16 = message.what;
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27718a;
        if (i16 == 1) {
            WxaLiteAppTransparentUI.H6(wxaLiteAppTransparentUI, "openLiteAppANR");
        } else {
            if (i16 != 2) {
                return;
            }
            WxaLiteAppTransparentUI.H6(wxaLiteAppTransparentUI, "openLiteAppLoadingError");
        }
    }
}
