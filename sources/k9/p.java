package k9;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f287782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f287783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f287784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f287785g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f287786h;

    public p(s sVar, int i16, int i17, int i18, float f16) {
        this.f287786h = sVar;
        this.f287782d = i16;
        this.f287783e = i17;
        this.f287784f = i18;
        this.f287785g = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287786h.f287792b.l(this.f287782d, this.f287783e, this.f287784f, this.f287785g);
    }
}
