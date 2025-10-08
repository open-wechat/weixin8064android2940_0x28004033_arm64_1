package cn1;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f25391d;

    public i(o oVar) {
        this.f25391d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f25391d.f25419s;
        if (lVar != null) {
            lVar.invoke(gn1.c.f254669i);
        }
    }
}
