package com.tencent.mm.plugin.game.luggage.liteapp.ui;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import rj1.f0;
import sj1.u;

@ve0.a
/* loaded from: classes6.dex */
final class c implements com.tencent.mm.ipcinvoker.j {
    private c() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws IllegalAccessException, InstantiationException {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            m2.e("MicroMsg.GameLiteActionBar", "InvokeTask, mm received invalid data", null);
            return;
        }
        String string = bundle.getString("userName");
        String string2 = bundle.getString("exportId");
        String string3 = bundle.getString("byPass");
        int i16 = ((f0) ((u) j1.s(u.class))).i(string);
        ((f0) ((u) j1.s(u.class))).q(a3.f181960a, string, string2, 9, i16, string3, null);
    }
}
