package com.tencent.mm.plugin.clean.model;

import android.os.CancellationSignal;
import com.tencent.mm.sdk.platformtools.m2;
import jo1.u;
import jo3.a;
import vl1.e;
import vl1.x;

/* loaded from: classes10.dex */
public class SubCoreClean$BgCalcTask extends a {
    @Override // jo3.a
    public void onTaskCanceled() {
        m2.j("MicroMsg.SubCoreClean", "BgCalcTask canceled", null);
        if (u.f281605i) {
            return;
        }
        x xVar = x.f384279a;
        e eVar = x.f384283e;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // jo3.a
    public boolean onTaskExecute(CancellationSignal cancellationSignal) {
        m2.j("MicroMsg.SubCoreClean", "BgCalcTask invoked, wait for account ready...", null);
        if (u.f281605i) {
            return !cancellationSignal.isCanceled();
        }
        u.aa().requireAccountInitialized();
        x xVar = x.f384279a;
        e eVar = x.f384283e;
        if (eVar != null) {
            eVar.a();
        }
        boolean zV = xVar.v();
        m2.j("MicroMsg.SubCoreClean", "BgCalcTask done", null);
        return zV;
    }
}
