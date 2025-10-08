package p003if;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269722d;

    public s0(f fVar) {
        this.f269722d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269722d;
        m2.j(fVar.B(), "*** handler(%s) handlePluginDestroy", fVar.q());
        if (!fVar.X) {
            fVar.W();
        } else if (fVar.G() && fVar.J(false)) {
            fVar.V = true;
            fVar.f269676z1 = true;
        }
        fVar.u();
    }
}
