package j12;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275996e;

    public f(i iVar, int i16) {
        this.f275995d = iVar;
        this.f275996e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f275995d.b("computeDelaySecond=" + this.f275996e);
    }
}
