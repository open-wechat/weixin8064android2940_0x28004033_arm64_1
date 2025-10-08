package wh3;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392090d;

    public d(l lVar) {
        this.f392090d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t63.e eVar = this.f392090d.f392111v;
        if (eVar != null) {
            eVar.a();
        }
    }
}
