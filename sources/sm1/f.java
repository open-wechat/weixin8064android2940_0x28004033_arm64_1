package sm1;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f357341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f357342e;

    public f(i iVar, di5.a aVar) {
        this.f357341d = iVar;
        this.f357342e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f357341d;
        iVar.f357358d = iVar.itemView.getHeight();
        iVar.f357359e = iVar.itemView.getWidth();
        this.f357342e.invoke();
    }
}
