package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import wq4.dk1;

/* loaded from: classes8.dex */
public final class xh extends i {

    /* renamed from: p */
    public final ViewGroup f109007p;

    /* renamed from: q */
    public final String f109008q;

    /* renamed from: r */
    public vb2.d f109009r;

    /* renamed from: s */
    public boolean f109010s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(ViewGroup entranceRoot, aj0.c statusMonitor) {
        super(entranceRoot, statusMonitor, null);
        kotlin.jvm.internal.o.g(entranceRoot, "entranceRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109007p = entranceRoot;
        this.f109008q = "MicroMsg.FinderLiveGameDynamicFramePlugin";
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void I0() {
        this.f109010s = true;
    }

    @Override // aj0.a
    public void J0() {
        this.f109010s = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (status.ordinal() != 123) {
            return;
        }
        s1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        vb2.d dVar = this.f109009r;
        if (dVar != null) {
            return dVar != null && dVar.f380810e;
        }
        return true;
    }

    public void s1() {
        dk1 dk1Var = ((zd2.v0) P0(zd2.v0.class)).G2;
        String str = this.f109008q;
        if (dk1Var == null) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "liveGameData is null", null);
            return;
        }
        if (!this.f109010s && dk1Var.getBoolean(3)) {
            if (dk1Var.getInteger(2) == 0) {
                Object[] objArr = new Object[1];
                vb2.d dVar = this.f109009r;
                objArr[0] = dVar != null ? dVar.f380806a : null;
                com.tencent.mm.sdk.platformtools.m2.e(str, "game_frameset_visibility is 0, id:%s", objArr);
                K0(8);
                return;
            }
            vb2.d dVar2 = this.f109009r;
            if (dVar2 != null) {
                Integer numValueOf = dVar2 != null ? Integer.valueOf(dVar2.f380811f) : null;
                kotlin.jvm.internal.o.e(numValueOf, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = numValueOf.intValue();
                if ((dk1Var.getInteger(2) & iIntValue) == 0) {
                    Object[] objArr2 = new Object[3];
                    vb2.d dVar3 = this.f109009r;
                    objArr2[0] = dVar3 != null ? dVar3.f380806a : null;
                    objArr2[1] = Integer.valueOf(iIntValue);
                    objArr2[2] = Integer.valueOf(dk1Var.getInteger(2));
                    com.tencent.mm.sdk.platformtools.m2.j(str, "frameSet id:%s is invisible, bit:%d, game_frameset_visibility:%d", objArr2);
                    K0(8);
                    return;
                }
                if (v0()) {
                    vb2.d dVar4 = this.f109009r;
                    if ((dVar4 == null || dVar4.f380809d) ? false : true) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "not support show in landscape", null);
                        K0(8);
                        return;
                    }
                }
                if (!v0()) {
                    vb2.d dVar5 = this.f109009r;
                    if ((dVar5 == null || dVar5.f380808c) ? false : true) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "not support show in portrait", null);
                        K0(8);
                        return;
                    }
                }
                K0(0);
                bi biVar = (bi) W0(bi.class);
                if (biVar != null) {
                    biVar.v1(dk1Var);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }
}
