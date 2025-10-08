package tn;

/* loaded from: classes8.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f365947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f365948e;

    public l(a aVar, di5.p pVar) {
        this.f365947d = aVar;
        this.f365948e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f365947d;
        if (((Boolean) aVar.f365928b.invoke()).booleanValue()) {
            return;
        }
        Integer numValueOf = Integer.valueOf(aVar.f365930d);
        di5.p pVar = this.f365948e;
        pVar.invoke(numValueOf, new k(aVar, pVar));
    }
}
