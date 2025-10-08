package fm3;

import c8.l0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import t8.q0;

/* loaded from: classes15.dex */
public final class c0 implements c8.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f231805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f231806e;

    public c0(e0 e0Var, y yVar) {
        this.f231805d = e0Var;
        this.f231806e = yVar;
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
        StringBuilder sb6 = new StringBuilder("onPlayerError error:");
        sb6.append(eVar != null ? eVar.getLocalizedMessage() : null);
        m2.j("MicroMsg.TTSFilePlayer", sb6.toString(), null);
        ((t0) t0.f344539d).g(new z(this.f231805d, this.f231806e));
    }

    @Override // c8.z
    public void w(boolean z16, int i16) {
        m2.j("MicroMsg.TTSFilePlayer", "onPlayerStateChanged playWhenReady:" + z16 + ", playbackState:" + i16, null);
        if (i16 == 3) {
            m2.j("MicroMsg.TTSFilePlayer", "play ready", null);
            ((t0) t0.f344539d).g(new b0(this.f231806e));
            return;
        }
        if (i16 != 4) {
            return;
        }
        m2.j("MicroMsg.TTSFilePlayer", "play end", null);
        ((t0) t0.f344539d).g(new a0(this.f231805d, this.f231806e));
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
