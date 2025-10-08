package a51;

import com.tencent.mm.plugin.appbrand.jsapi.l;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f1210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f1211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1213g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f1214h;

    public b(d dVar, l lVar, int i16, int i17, String str) {
        this.f1210d = dVar;
        this.f1211e = lVar;
        this.f1212f = i16;
        this.f1213g = i17;
        this.f1214h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1210d.F(this.f1211e, this.f1212f, this.f1213g, this.f1214h);
    }
}
