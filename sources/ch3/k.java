package ch3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f23842f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f23843g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f23844h;

    public k(m mVar, boolean z16, String str, String str2, long j16) {
        this.f23840d = mVar;
        this.f23841e = z16;
        this.f23842f = str;
        this.f23843g = str2;
        this.f23844h = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((RadarViewController) this.f23840d.f23848d).n(this.f23841e, this.f23842f, this.f23843g, this.f23844h);
    }
}
