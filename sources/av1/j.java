package av1;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f9570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9571e;

    public j(di5.l lVar, boolean z16) {
        this.f9570d = lVar;
        this.f9571e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f9570d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.f9571e));
        }
    }
}
