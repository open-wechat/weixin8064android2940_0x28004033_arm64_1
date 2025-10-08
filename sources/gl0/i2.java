package gl0;

/* loaded from: classes11.dex */
public final class i2 extends j2 {
    public i2() {
        super(6);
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
        if (dh.m.z(tVar.c().f391848b)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-sysDoze", null);
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingSystemDoze", null);
        if (a()) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        return null;
    }
}
