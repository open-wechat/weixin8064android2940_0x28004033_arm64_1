package b13;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f11050e;

    public r(w wVar, int i16) {
        this.f11050e = wVar;
        this.f11049d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f11050e.f11064a.c(this.f11049d);
    }
}
