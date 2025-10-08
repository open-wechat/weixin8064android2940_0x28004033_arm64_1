package de2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f210394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210395e;

    public g4(boolean z16, k4 k4Var) {
        this.f210394d = z16;
        this.f210395e = k4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh0.p pVar;
        vh0.p pVar2;
        vh0.p pVar3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SWITCH_MODE_FROM_MINIWINDOW", this.f210394d);
        k4 k4Var = this.f210395e;
        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", ((zd2.v0) k4Var.c(zd2.v0.class)).Y3());
        th0.q qVar = k4Var.f389174e;
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", (qVar == null || (pVar3 = qVar.D) == null) ? false : pVar3.f381735i);
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            aVar.statusChange(aj0.b.T3, bundle);
        }
        if (((zd2.v0) k4Var.c(zd2.v0.class)).W4()) {
            return;
        }
        if (((zd2.v0) k4Var.c(zd2.v0.class)).Y3()) {
            th0.q qVar2 = k4Var.f389174e;
            if (qVar2 == null || (pVar2 = qVar2.D) == null) {
                return;
            }
            pVar2.l();
            return;
        }
        th0.q qVar3 = k4Var.f389174e;
        if (qVar3 == null || (pVar = qVar3.D) == null) {
            return;
        }
        pVar.m();
    }
}
