package p003if;

import m71.e;

/* loaded from: classes8.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f269723d;

    public t(f fVar) {
        this.f269723d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269723d;
        e eVar = fVar.f269646h;
        if (eVar == null || eVar.isPlaying()) {
            return;
        }
        fVar.K(false, true);
    }
}
