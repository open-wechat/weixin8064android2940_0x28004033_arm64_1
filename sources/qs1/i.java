package qs1;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ is1.a f339479d;

    public i(is1.a aVar) {
        this.f339479d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        is1.a aVar = this.f339479d;
        int iMax = Math.max(aVar.f272307c.getWidth(), aVar.f272306b.getWidth());
        aVar.f272307c.setWidth(iMax);
        aVar.f272306b.setWidth(iMax);
    }
}
