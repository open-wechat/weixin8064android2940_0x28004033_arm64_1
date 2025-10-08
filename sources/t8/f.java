package t8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f362133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Format f362134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f362135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f362136g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f362137h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f362138i;

    public f(h hVar, int i16, Format format, int i17, Object obj, long j16) {
        this.f362138i = hVar;
        this.f362133d = i16;
        this.f362134e = format;
        this.f362135f = i17;
        this.f362136g = obj;
        this.f362137h = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f362138i;
        hVar.f362144b.a(this.f362133d, this.f362134e, this.f362135f, this.f362136g, h.a(hVar, this.f362137h));
    }
}
