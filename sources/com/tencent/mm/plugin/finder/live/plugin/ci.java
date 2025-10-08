package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes3.dex */
public final class ci extends i {

    /* renamed from: p */
    public final com.tencent.mm.plugin.finder.live.widget.qi f106240p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(ViewGroup gameWidgetRoot, aj0.c statusMonitor) {
        super(gameWidgetRoot, statusMonitor, null);
        kotlin.jvm.internal.o.g(gameWidgetRoot, "gameWidgetRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = gameWidgetRoot.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f106240p = new com.tencent.mm.plugin.finder.live.widget.qi(context, gameWidgetRoot, statusMonitor, this);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((zd2.v0) P0(zd2.v0.class)).W4() || i16 != 0) {
            super.K0(i16);
            return;
        }
        qb2.dd ddVarV0 = V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).m(this.f106240p, i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.qi qiVar = this.f106240p;
        i iVar = qiVar.f112921e;
        e72.d0 d0Var = (e72.d0) iVar.T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.pi(qiVar));
    }
}
