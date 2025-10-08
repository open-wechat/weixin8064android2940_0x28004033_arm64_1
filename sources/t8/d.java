package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h9.n f362104d;

    /* renamed from: e */
    public final /* synthetic */ int f362105e;

    /* renamed from: f */
    public final /* synthetic */ int f362106f;

    /* renamed from: g */
    public final /* synthetic */ Format f362107g;

    /* renamed from: h */
    public final /* synthetic */ int f362108h;

    /* renamed from: i */
    public final /* synthetic */ Object f362109i;

    /* renamed from: m */
    public final /* synthetic */ long f362110m;

    /* renamed from: n */
    public final /* synthetic */ long f362111n;

    /* renamed from: o */
    public final /* synthetic */ long f362112o;

    /* renamed from: p */
    public final /* synthetic */ long f362113p;

    /* renamed from: q */
    public final /* synthetic */ long f362114q;

    /* renamed from: r */
    public final /* synthetic */ h f362115r;

    public d(h hVar, h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
        this.f362115r = hVar;
        this.f362104d = nVar;
        this.f362105e = i16;
        this.f362106f = i17;
        this.f362107g = format;
        this.f362108h = i18;
        this.f362109i = obj;
        this.f362110m = j16;
        this.f362111n = j17;
        this.f362112o = j18;
        this.f362113p = j19;
        this.f362114q = j26;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f362115r;
        hVar.f362144b.c(this.f362104d, this.f362105e, this.f362106f, this.f362107g, this.f362108h, this.f362109i, h.a(hVar, this.f362110m), h.a(hVar, this.f362111n), this.f362112o, this.f362113p, this.f362114q);
    }
}
