package hu0;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f265024d;

    public m1(n1 n1Var) {
        this.f265024d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "appForegroundListener onAppBackground", null);
        n1 n1Var = this.f265024d;
        w1.b(n1Var.f265029d);
        Iterator it = n1Var.f265029d.f265147e.entrySet().iterator();
        while (it.hasNext()) {
            v1 v1Var = (v1) n1Var.f265029d.f265147e.remove(((Map.Entry) it.next()).getKey());
            Object[] objArr = new Object[1];
            objArr[0] = v1Var != null ? v1Var.toString() : "null";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "remove %s", objArr);
        }
    }
}
