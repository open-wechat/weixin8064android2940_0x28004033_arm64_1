package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class h5 implements i40.x {

    /* renamed from: a */
    public final /* synthetic */ i5 f135068a;

    public h5(i5 i5Var) {
        this.f135068a = i5Var;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        i5 i5Var = this.f135068a;
        if (i16 != 64506) {
            i5Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendAppMessage", "onSnsActivityResult receive other code(not $REQ_SNS_SHARE_CODE): $resultCode", null);
            i5Var.f134946e.b("unknown requestcode");
        } else if (i17 == -1) {
            i5Var.f134946e.d();
        } else if (i17 == 0) {
            i5Var.f134946e.b("cancel");
        } else {
            i5Var.f134946e.b("activity result is invalid, result code: $resultCode");
        }
    }
}
