package d72;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f208499d;

    public a(b bVar) {
        this.f208499d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f208499d;
        if (bVar.I3()) {
            di5.a aVar = bVar.f208504h;
            if (aVar != null) {
                if (aVar != null) {
                    aVar.invoke();
                }
                bVar.f208504h = null;
                return;
            }
            return;
        }
        di5.a aVar2 = bVar.f208503g;
        if (aVar2 != null) {
            if (aVar2 != null) {
                aVar2.invoke();
            }
            bVar.f208503g = null;
        }
    }
}
