package com.tencent.mm.plugin.ilink.net_change;

import android.os.Bundle;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class h implements a {
    @Override // com.tencent.mm.plugin.ilink.net_change.a
    public void a() {
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "startListen: ", null);
        c(0);
    }

    @Override // com.tencent.mm.plugin.ilink.net_change.a
    public void b() {
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "stopListen: ", null);
        c(1);
    }

    public final void c(int i16) {
        String str = z.f51272c;
        m2.j("MicroMsg.NetworkChangeSubProcessImpl", "hy: %s operate network change: %d", str, Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        bundle.putString("from_process", str);
        bundle.putInt("opcode", i16);
        d0.d(z9.f182649a, bundle, f.class, new g(str));
    }
}
