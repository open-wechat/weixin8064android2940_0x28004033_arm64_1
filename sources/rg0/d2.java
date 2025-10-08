package rg0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zq.q f345484d;

    public d2(g2 g2Var, zq.q qVar) {
        this.f345484d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        e2 e2Var = (e2) this.f345484d.get();
        if (e2Var == null) {
            m2.e("MicroMsg.StorageManager", "Fail to get impl class of extendable itf: %s", e2.class.getName());
        } else {
            m2.j("MicroMsg.StorageManager", "Invoke extension: %s", e2Var.getClass().getName());
            j1.u().c(j1.u().f345459f.f427745b, e2Var.p5(), false);
        }
    }
}
