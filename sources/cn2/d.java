package cn2;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f25430d;

    public d(e eVar) {
        this.f25430d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f25430d;
        if (eVar.f25440o) {
            ti3.h hVar = eVar.f25434f;
            if (hVar != null) {
                hVar.b(eVar.f25439n);
                return;
            }
            return;
        }
        ti3.h hVar2 = eVar.f25434f;
        if (hVar2 != null) {
            hVar2.c(eVar.f25439n);
        }
    }
}
