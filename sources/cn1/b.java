package cn1;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f25380d;

    public b(o oVar) {
        this.f25380d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gn1.c cVar = gn1.c.f254669i;
        o oVar = this.f25380d;
        oVar.f25418r = cVar;
        di5.l lVar = oVar.f25419s;
        if (lVar != null) {
            lVar.invoke(cVar);
        }
    }
}
