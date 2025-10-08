package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v0 implements t21.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f14997d;

    public v0(c1 c1Var) {
        this.f14997d = c1Var;
    }

    @Override // t21.a
    public void N2(t21.h hVar) {
        m2.j("MicroMsg.MediaCastDeviceManager", "[reconnect]onUpdateDevice", null);
    }

    @Override // t21.a
    public void o(t21.h hVar) {
        m2.j("MicroMsg.MediaCastDeviceManager", "[reconnect]onRemoveDevice", null);
    }

    @Override // t21.a
    public void z2(t21.h hVar) {
        t21.c cVar;
        String str = (hVar == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360311i;
        if (str == null) {
            str = "";
        }
        m2.j("MicroMsg.MediaCastDeviceManager", "[reconnect]onAddDevice, udn = ".concat(str), null);
        c1 c1Var = this.f14997d;
        if (hVar == null || wk5.n0.K(str)) {
            di5.l lVar = c1Var.f14870f;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        t21.c cVar2 = c1Var.c().f360317a;
        if (kotlin.jvm.internal.o.b(str, cVar2 != null ? cVar2.f360311i : null)) {
            di5.l lVar2 = c1Var.f14870f;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.TRUE);
            }
            ((gi5.b) c1Var.f14866b).d(c1Var, c1.f14864m[0], hVar);
        }
    }
}
