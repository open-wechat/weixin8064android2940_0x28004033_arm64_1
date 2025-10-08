package com.tencent.mm.plugin.offline;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class p implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f143676d;

    public p(q qVar) {
        this.f143676d = qVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        q qVar = this.f143676d;
        if (qVar.f143680b != null) {
            if (!j1.a()) {
                e4 e4Var = qVar.f143680b;
                int i16 = q.f143677c;
                long j16 = 5000;
                e4Var.c(j16, j16);
                return false;
            }
            if (pd3.l.k()) {
                qVar.getClass();
                m2.j("MicroMsg.OfflineGetMsgLogic", "doGetOfflineMsg doScene:NetSceneOfflineGetMsg", null);
                nd3.e eVar = new nd3.e();
                j1.i();
                j1.n().f345592b.g(eVar);
            }
        }
        return false;
    }
}
