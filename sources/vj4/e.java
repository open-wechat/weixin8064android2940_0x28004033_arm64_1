package vj4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f383487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383489f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f383490g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f383491h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f383492i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f383493m;

    public e(m mVar, String str, int i16, int i17, String str2, String str3, int i18) {
        this.f383487d = mVar;
        this.f383488e = str;
        this.f383489f = i16;
        this.f383490g = i17;
        this.f383491h = str2;
        this.f383492i = str3;
        this.f383493m = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f383487d.f383536a, "doReport url=" + this.f383488e + ", scene=" + this.f383489f + ", keyWordScanTime=" + this.f383490g, null);
        xc3.r.INSTANCE.Ha(this.f383488e, this.f383491h, this.f383492i, this.f383493m, this.f383489f);
    }
}
