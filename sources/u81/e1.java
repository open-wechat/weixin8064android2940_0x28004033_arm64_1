package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e1 implements t21.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f371337d;

    public e1(k1 k1Var) {
        this.f371337d = k1Var;
    }

    @Override // t21.a
    public void N2(t21.h hVar) {
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "reconnect: onUpdateDevice", null);
    }

    @Override // t21.a
    public void o(t21.h hVar) {
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "reconnect: onRemoveDevice", null);
    }

    @Override // t21.a
    public void z2(t21.h hVar) {
        t21.c cVar;
        String str = (hVar == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360311i;
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "onAddDevice: udn = ".concat(str), null);
        k1 k1Var = this.f371337d;
        if (hVar == null || wk5.n0.K(str)) {
            di5.l lVar = k1Var.f371376h;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        t21.c cVar2 = k1Var.b().f360317a;
        if (kotlin.jvm.internal.o.b(str, cVar2 != null ? cVar2.f360311i : null)) {
            di5.l lVar2 = k1Var.f371376h;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.TRUE);
            }
            ((gi5.b) k1Var.f371371c).d(k1Var, k1.f371368k[0], hVar);
        }
    }
}
