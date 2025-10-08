package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.List;
import wq4.a22;

/* loaded from: classes.dex */
public final class q5 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final Activity f107927p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.ji f107928q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        this.f107927p = (Activity) context;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 123) {
            com.tencent.mm.plugin.finder.live.widget.ji jiVar = this.f107928q;
            if (jiVar != null) {
                List list = ((zd2.v0) jiVar.f112202h.a(zd2.v0.class)).Y3;
                a22 a22Var = list != null ? (a22) ph5.n0.X(list) : null;
                if ((a22Var != null ? a22Var.getInteger(1) : 0) != 0) {
                    ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.ii(a22Var != null ? a22Var.getString(2) : null, jiVar));
                    if (a22Var == null) {
                        return;
                    }
                    a22Var.set(1, 0);
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal != 212) {
            return;
        }
        if (this.f107928q == null) {
            com.tencent.mm.plugin.finder.live.widget.ji jiVar2 = new com.tencent.mm.plugin.finder.live.widget.ji(this.f107927p, S0());
            this.f107928q = jiVar2;
            this.f3734d.addView(jiVar2);
            com.tencent.mm.plugin.finder.live.widget.ji jiVar3 = this.f107928q;
            if (jiVar3 != null) {
                jiVar3.a(this);
            }
        }
        com.tencent.mm.plugin.finder.live.widget.ji jiVar4 = this.f107928q;
        if (jiVar4 != null) {
            jiVar4.d();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.plugin.finder.live.widget.ji jiVar = this.f107928q;
        if (jiVar != null) {
            jiVar.f113775f = null;
            jiVar.b();
            jiVar.f112205n.setOnVisibilityListener(null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.plugin.finder.live.widget.ji jiVar = this.f107928q;
        if (jiVar != null) {
            jiVar.a(this);
        }
    }
}
