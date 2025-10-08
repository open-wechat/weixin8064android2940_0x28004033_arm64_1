package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;
import wq4.q04;
import xm2.ha;

/* loaded from: classes14.dex */
public final class z0 implements e1 {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoBulletView f218300d;

    public z0(MegaVideoBulletView megaVideoBulletView) {
        this.f218300d = megaVideoBulletView;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
        this.f218300d.c();
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        ah0.v.V(new u0(this.f218300d));
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
        di5.a onAfterPlaySeekListener = this.f218300d.getOnAfterPlaySeekListener();
        if (onAfterPlaySeekListener != null) {
            onAfterPlaySeekListener.invoke();
        }
    }

    @Override // e32.e1
    public void a(int i16) {
        ah0.v.V(new y0(this.f218300d, i16));
    }

    @Override // xm2.pa
    public void b(float f16) {
        ah0.v.V(new x0(this.f218300d, f16));
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, b74.d dVar) {
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
    }

    @Override // e32.e1
    public void r() {
        di5.a onAfterPlaySeekListener = this.f218300d.getOnAfterPlaySeekListener();
        if (onAfterPlaySeekListener != null) {
            onAfterPlaySeekListener.invoke();
        }
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        ah0.v.V(new v0(this.f218300d));
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
        ah0.v.V(new w0(this.f218300d, i16, i17));
    }
}
