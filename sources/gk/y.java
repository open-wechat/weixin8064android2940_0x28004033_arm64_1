package gk;

import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f247836d;

    public y(z zVar) {
        this.f247836d = new WeakReference(zVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        gf0.f fVarG;
        z zVar = (z) this.f247836d.get();
        if (zVar == null || zVar.d() == null || (fVarG = ((ul.g) zVar.d()).g()) == null || !fVarG.u()) {
            return;
        }
        fVarG.y(false);
        zVar.D(false);
        zVar.q();
    }
}
