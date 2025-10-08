package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes10.dex */
public final class j2 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IAdpfState f63490d;

    public j2(IAdpfState iAdpfState) {
        this.f63490d = iAdpfState;
    }

    public final void a(boolean z16) {
        if (nl.o.j(false, 1, null)) {
            if (nl.o.k(nl.o.a() ? 20 : 200)) {
                String[] strArr = new String[3];
                strArr[0] = "AdpfStates";
                strArr[1] = z16 ? "toggleOn" : "toggleOff";
                strArr[2] = this.f63490d.getName();
                zn.a.a(10002, "ThreadProfiler", null, null, strArr);
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        StringBuilder sb6 = new StringBuilder("stateChanged: ");
        IAdpfState iAdpfState = this.f63490d;
        sb6.append(iAdpfState.getName());
        sb6.append(" >> off");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfState", sb6.toString(), null);
        ((s0) ((c70.f) bv4.n0.c(c70.f.class))).aa(iAdpfState.getName(), false);
        a(false);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        StringBuilder sb6 = new StringBuilder("stateChanged: ");
        IAdpfState iAdpfState = this.f63490d;
        sb6.append(iAdpfState.getName());
        sb6.append(" >> on");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfState", sb6.toString(), null);
        ((s0) ((c70.f) bv4.n0.c(c70.f.class))).aa(iAdpfState.getName(), true);
        a(true);
    }
}
