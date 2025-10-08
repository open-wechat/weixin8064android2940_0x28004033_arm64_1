package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

@ve0.a
/* loaded from: classes6.dex */
final class t implements com.tencent.mm.ipcinvoker.j {
    private t() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws IllegalAccessException, InstantiationException {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            m2.e("MicroMsg.GameWebActionBar", "InvokeTask, mm received invalid data", null);
            return;
        }
        String string = bundle.getString("userName");
        String string2 = bundle.getString("exportId");
        String string3 = bundle.getString("byPass");
        int i16 = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).i(string);
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).q(a3.f181960a, string, string2, 9, i16, string3, null);
    }
}
