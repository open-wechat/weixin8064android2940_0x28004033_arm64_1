package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h9.n f362082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f362083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f362084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Format f362085g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f362086h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f362087i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f362088m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f362089n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f362090o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f362091p;

    public b(h hVar, h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18) {
        this.f362091p = hVar;
        this.f362082d = nVar;
        this.f362083e = i16;
        this.f362084f = i17;
        this.f362085g = format;
        this.f362086h = i18;
        this.f362087i = obj;
        this.f362088m = j16;
        this.f362089n = j17;
        this.f362090o = j18;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f362091p;
        hVar.f362144b.B(this.f362082d, this.f362083e, this.f362084f, this.f362085g, this.f362086h, this.f362087i, h.a(hVar, this.f362088m), h.a(hVar, this.f362089n), this.f362090o);
    }
}
