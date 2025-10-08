package iw0;

/* loaded from: classes3.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f273150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f273151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f273152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f273153g;

    public h(i iVar, CharSequence charSequence, int i16, int i17) {
        this.f273150d = iVar;
        this.f273151e = charSequence;
        this.f273152f = i16;
        this.f273153g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f273150d.g(this.f273151e, this.f273152f, this.f273153g);
    }
}
