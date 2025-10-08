package l83;

/* loaded from: classes12.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f296630d;

    public l(p pVar) {
        this.f296630d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f296630d;
        if (pVar.f296662j) {
            return;
        }
        pVar.d().setVisibility(4);
    }
}
