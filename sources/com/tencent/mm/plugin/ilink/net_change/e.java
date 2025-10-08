package com.tencent.mm.plugin.ilink.net_change;

import android.os.Bundle;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.network.r0;
import com.tencent.mm.plugin.ilink.net_change.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e extends r0 {
    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "onNetworkChange() called with: st = " + i16, null);
        for (String str : f.f133960d) {
            o.d(str);
            String strC = w4.c(a3.f181960a);
            String str2 = z.f51272c;
            m2.j("MicroMsg.NetworkChangeSubProcessImpl", "hy: %s on network changed: %d, changed to %s, %s", str2, Integer.valueOf(i16), strC, str);
            Bundle bundle = new Bundle();
            bundle.putString("from_process", str2);
            bundle.putInt("newState", i16);
            d0.d(str, bundle, f.a.class, new d(str2));
        }
    }
}
