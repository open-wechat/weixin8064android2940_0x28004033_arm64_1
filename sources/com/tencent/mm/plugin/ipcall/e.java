package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f133969d;

    public e(j jVar) {
        this.f133969d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (r.Ia().c()) {
            return;
        }
        m2.j("MicroMsg.IPCallManager", "timeout! still not accept!", null);
        j jVar = this.f133969d;
        if (jVar.l(9, 12)) {
            jVar.k(9, null, a3.f181960a.getString(R.string.aq1), 2);
        }
    }
}
