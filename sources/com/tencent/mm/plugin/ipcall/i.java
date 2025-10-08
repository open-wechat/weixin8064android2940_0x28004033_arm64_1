package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i implements d4 {

    /* renamed from: d */
    public final /* synthetic */ j f133972d;

    public i(j jVar) {
        this.f133972d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        l lVar;
        j jVar = this.f133972d;
        jVar.m();
        if (!r.Ia().c() || (lVar = jVar.f133974d) == null) {
            return true;
        }
        l6 l6Var = (l6) lVar;
        int iH1 = (int) x8.H1(r.fa().f134038i.f133986s);
        if (iH1 <= 0) {
            iH1 = 0;
        }
        l6Var.A = iH1;
        l6Var.g(5);
        return true;
    }
}
