package gl0;

/* loaded from: classes11.dex */
public final class c2 extends j2 {
    public c2() {
        super(7);
    }

    @Override // gl0.j2
    public boolean a() {
        if (!j2.f254112b.a() || !nl.k.j(nl.k.N, null, 1, null)) {
            return false;
        }
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        wg.c cVarC = tVar.c();
        if (cVarC.c()) {
            return true;
        }
        cVarC.f();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-battRestrict", null);
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingBatteryRestrict", null);
        if (a()) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        return null;
    }
}
