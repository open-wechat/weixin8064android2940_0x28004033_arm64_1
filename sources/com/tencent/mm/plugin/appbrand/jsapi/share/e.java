package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Bundle;

@ve0.a
/* loaded from: classes6.dex */
final class e implements com.tencent.mm.ipcinvoker.i<Bundle, Bundle> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        try {
            ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).ma(bundle.getInt("action"), bundle);
            if (rVar == null) {
                return;
            }
        } catch (Exception unused) {
            if (rVar == null) {
                return;
            }
        } catch (Throwable th6) {
            if (rVar != null) {
                try {
                    rVar.a(Bundle.EMPTY);
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
        try {
            rVar.a(Bundle.EMPTY);
        } catch (Exception unused3) {
        }
    }
}
