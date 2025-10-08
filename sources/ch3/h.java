package ch3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;

/* loaded from: classes7.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f23832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f23833g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f23834h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f23835i;

    public h(m mVar, boolean z16, boolean z17, String str, String str2, long j16) {
        this.f23830d = mVar;
        this.f23831e = z16;
        this.f23832f = z17;
        this.f23833g = str;
        this.f23834h = str2;
        this.f23835i = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((RadarViewController) this.f23830d.f23848d).g(this.f23831e, this.f23832f, this.f23833g, this.f23834h, this.f23835i);
    }
}
