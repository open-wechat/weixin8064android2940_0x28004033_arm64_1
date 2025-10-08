package g93;

import b93.s;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c93.a f236865d;

    public a(c93.a aVar) {
        this.f236865d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c93.a aVar = this.f236865d;
        if (aVar != null) {
            s sVar = (s) aVar;
            sVar.f13426a.S(sVar.f13427b);
        }
    }
}
