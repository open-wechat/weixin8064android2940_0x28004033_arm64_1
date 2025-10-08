package kd5;

import gd5.h;
import qd5.m;

/* loaded from: classes15.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f288551d;

    public b(c cVar) {
        this.f288551d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h.f("Soter.SoterBiometricCanceller", "hy: waiting for %s ms not callback to system callback. cancel manually", 350L);
        this.f288551d.getClass();
        m.c().d();
    }
}
