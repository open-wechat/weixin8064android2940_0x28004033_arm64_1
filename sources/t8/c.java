package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h9.n f362092d;

    /* renamed from: e */
    public final /* synthetic */ int f362093e;

    /* renamed from: f */
    public final /* synthetic */ int f362094f;

    /* renamed from: g */
    public final /* synthetic */ Format f362095g;

    /* renamed from: h */
    public final /* synthetic */ int f362096h;

    /* renamed from: i */
    public final /* synthetic */ Object f362097i;

    /* renamed from: m */
    public final /* synthetic */ long f362098m;

    /* renamed from: n */
    public final /* synthetic */ long f362099n;

    /* renamed from: o */
    public final /* synthetic */ long f362100o;

    /* renamed from: p */
    public final /* synthetic */ long f362101p;

    /* renamed from: q */
    public final /* synthetic */ long f362102q;

    /* renamed from: r */
    public final /* synthetic */ h f362103r;

    public c(h hVar, h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
        this.f362103r = hVar;
        this.f362092d = nVar;
        this.f362093e = i16;
        this.f362094f = i17;
        this.f362095g = format;
        this.f362096h = i18;
        this.f362097i = obj;
        this.f362098m = j16;
        this.f362099n = j17;
        this.f362100o = j18;
        this.f362101p = j19;
        this.f362102q = j26;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f362103r;
        hVar.f362144b.u(this.f362092d, this.f362093e, this.f362094f, this.f362095g, this.f362096h, this.f362097i, h.a(hVar, this.f362098m), h.a(hVar, this.f362099n), this.f362100o, this.f362101p, this.f362102q);
    }
}
