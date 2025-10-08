package dv0;

import com.tencent.mars.comm.WakerLock;

/* loaded from: classes10.dex */
public class g2 implements WakerLock.IAutoUnlockCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f216325a;

    public g2(f2 f2Var) {
        this.f216325a = f2Var;
    }

    @Override // com.tencent.mars.comm.WakerLock.IAutoUnlockCallback
    public void autoUnlockCallback() {
        f2 f2Var = this.f216325a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncService", "ERROR: %s auto unlock syncWakerLock", f2Var.f216307e);
        w wVar = f2Var.f216307e;
        if (wVar == null) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(11098, 3550, "" + vs4.c.f385905a + ';' + hv0.a.a());
            fVar.idkeyStat(99L, 48L, 1L, false);
            return;
        }
        if ((wVar instanceof gv0.c) || (wVar instanceof x)) {
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.c(11098, 3551, "" + vs4.c.f385905a + ';' + hv0.a.a());
            fVar2.idkeyStat(99L, 49L, 1L, false);
            return;
        }
        if (wVar instanceof gv0.d) {
            ql3.f fVar3 = ql3.f.INSTANCE;
            fVar3.c(11098, 3552, "" + vs4.c.f385905a + ';' + hv0.a.a());
            fVar3.idkeyStat(99L, 50L, 1L, false);
            return;
        }
        if (wVar instanceof gv0.b) {
            ql3.f fVar4 = ql3.f.INSTANCE;
            fVar4.c(11098, 3553, "" + vs4.c.f385905a + ';' + hv0.a.a());
            fVar4.idkeyStat(99L, 51L, 1L, false);
            return;
        }
        ql3.f fVar5 = ql3.f.INSTANCE;
        fVar5.c(11098, 3554, "" + vs4.c.f385905a + ';' + hv0.a.a());
        fVar5.idkeyStat(99L, 52L, 1L, false);
    }
}
