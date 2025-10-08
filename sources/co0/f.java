package co0;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f25536d;

    /* renamed from: e */
    public final /* synthetic */ int f25537e;

    /* renamed from: f */
    public final /* synthetic */ String f25538f;

    /* renamed from: g */
    public final /* synthetic */ String f25539g;

    /* renamed from: h */
    public final /* synthetic */ Boolean f25540h;

    public f(g gVar, int i16, String str, String str2, Boolean bool) {
        this.f25536d = gVar;
        this.f25537e = i16;
        this.f25538f = str;
        this.f25539g = str2;
        this.f25540h = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25536d.d(this.f25537e, this.f25538f, this.f25539g, this.f25540h);
    }
}
