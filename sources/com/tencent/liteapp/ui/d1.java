package com.tencent.liteapp.ui;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class d1 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27667a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(WxaLiteAppUI wxaLiteAppUI, Looper looper) {
        super(looper);
        this.f27667a = wxaLiteAppUI;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws JSONException {
        int i16 = message.what;
        WxaLiteAppUI wxaLiteAppUI = this.f27667a;
        if (i16 == 1) {
            WxaLiteAppUI.K6(wxaLiteAppUI, "openLiteAppANR");
        } else {
            if (i16 != 2) {
                return;
            }
            WxaLiteAppUI.K6(wxaLiteAppUI, "openLiteAppLoadingError");
        }
    }
}
