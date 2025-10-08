package te1;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f363831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f363832e;

    public r(int i16, String str) {
        this.f363831d = i16;
        this.f363832e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.f363833a.f(new q(this.f363831d, this.f363832e));
    }
}
