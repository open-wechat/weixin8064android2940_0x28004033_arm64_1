package cn1;

/* loaded from: classes11.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f25392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gn1.c f25393e;

    public j(o oVar, gn1.c cVar) {
        this.f25392d = oVar;
        this.f25393e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f25392d.f25419s;
        if (lVar != null) {
            lVar.invoke(this.f25393e);
        }
    }
}
