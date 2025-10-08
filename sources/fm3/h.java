package fm3;

import c8.l0;
import com.tencent.mm.sdk.platformtools.m2;
import t8.q0;

/* loaded from: classes15.dex */
public final class h implements c8.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f231816d;

    public h(di5.l lVar) {
        this.f231816d = lVar;
    }

    @Override // c8.z
    public void b(boolean z16) {
    }

    @Override // c8.z
    public void i(l0 l0Var, Object obj) {
    }

    @Override // c8.z
    public void k(q0 q0Var, g9.n nVar) {
    }

    @Override // c8.z
    public void m(c8.e eVar) {
        StringBuilder sb6 = new StringBuilder("onExoPlayError, error type:");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f20498d) : null);
        sb6.append(", message:");
        sb6.append(eVar != null ? eVar.getLocalizedMessage() : null);
        m2.e("MicroMsg.RingtonePlayer", sb6.toString(), null);
        this.f231816d.invoke(eVar);
    }

    @Override // c8.z
    public void w(boolean z16, int i16) {
    }

    @Override // c8.z
    public void x(int i16) {
    }

    @Override // c8.z
    public void y(c8.y yVar) {
    }

    @Override // c8.z
    public void z() {
    }
}
