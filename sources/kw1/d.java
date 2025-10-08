package kw1;

import com.tencent.mm.sdk.platformtools.m2;
import yy0.k0;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ww1.b f294344d;

    /* renamed from: e */
    public final /* synthetic */ f f294345e;

    public d(f fVar, ww1.b bVar) {
        this.f294345e = fVar;
        this.f294344d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f294345e;
        lw1.c cVar = fVar.f294349e;
        ww1.b bVar = this.f294344d;
        ((lw1.a) cVar).a(bVar.f417760a);
        ((lw1.a) fVar.f294350f).a(bVar.f417760a);
        k0 k0Var = fVar.f294351g.f216941a;
        if (k0Var == null || bVar == null) {
            return;
        }
        new dx1.a(k0Var, bVar.f417760a, bVar.f417764e).a();
        m2.j("EdgeComputingDataStorage", "[EdgeComputingDataStorage] clearAllData configID : " + bVar.f417760a, null);
    }
}
