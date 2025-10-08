package sw0;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tw0.b f359403d;

    public l(tw0.b bVar) {
        this.f359403d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.f359410d.remove(Long.valueOf(this.f359403d.hashCode()));
    }
}
