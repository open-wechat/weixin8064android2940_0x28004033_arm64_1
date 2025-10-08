package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.feature.finder.live.k5;
import com.tencent.mm.sdk.platformtools.v9;
import qb2.nc;
import wq4.ie1;
import zd2.x6;

/* loaded from: classes3.dex */
public class h4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((k5) ((s00.z0) bv4.n0.c(s00.z0.class))).getClass();
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveShellService", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("stream_id");
        ie1 ie1Var = new ie1();
        ie1Var.set(2, stringExtra);
        ((x6) nc.f334681a.i(x6.class)).f444336m.postValue(ie1Var);
    }
}
