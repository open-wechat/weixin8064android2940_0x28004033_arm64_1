package p003if;

import af.u;
import com.tencent.mm.sdk.platformtools.m2;
import ze.i;

/* loaded from: classes8.dex */
public class l0 implements u {

    /* renamed from: a */
    public final /* synthetic */ f f269704a;

    public l0(f fVar) {
        this.f269704a = fVar;
    }

    @Override // af.u
    public void h() {
        m2.j(this.f269704a.B(), "playAudio mJustPlayAudio set false", null);
        if (this.f269704a.K1.getAndSet(false) || f.P1) {
            this.f269704a.Q(new k0(this));
        } else {
            m2.j(this.f269704a.B(), "ignore playVideo", null);
        }
    }

    @Override // af.u
    public void j() {
        f fVar = this.f269704a;
        m2.j(fVar.B(), "playAudio mJustPlayAudio set true", null);
        if (fVar.K1.getAndSet(true)) {
            m2.j(fVar.B(), "ignore playAudio", null);
            return;
        }
        j0 j0Var = new j0(this);
        q0 q0Var = new q0(fVar, j0Var);
        m2.j(fVar.B(), "getSnapshotAsync", null);
        fVar.N1 = q0Var;
        m2.j(fVar.B(), "takeScreenshot", null);
        i.b(fVar.f298016f, fVar.f298015e, fVar.f298014d);
        fVar.f269656q1.postDelayed(j0Var, 1000L);
    }
}
