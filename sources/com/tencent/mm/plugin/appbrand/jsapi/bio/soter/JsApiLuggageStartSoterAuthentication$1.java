package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
class JsApiLuggageStartSoterAuthentication$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        if (i16 == -1) {
            m2.j("MicroMsg.JsApiLuggageStartSoterAuthentication", "hy: soter auth ok", null);
            throw null;
        }
        if (i16 == 1) {
            m2.s("MicroMsg.JsApiLuggageStartSoterAuthentication", "hy: soter auth failed", null);
            throw null;
        }
        m2.e("MicroMsg.JsApiLuggageStartSoterAuthentication", "hy: soter user cancelled", null);
        throw null;
    }
}
