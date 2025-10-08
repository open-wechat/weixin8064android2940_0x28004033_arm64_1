package oe4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zh;

/* loaded from: classes10.dex */
public class e implements com.tencent.mm.wallet_core.g {
    public e(f fVar) {
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        m2.j("PayStartBalanceFetchEvent", "balance fetch process end", null);
        zh zhVar = new JsapiResultEvent().f51796g;
        zhVar.f214742a = 17;
        zhVar.f214743b = -1;
        return null;
    }
}
