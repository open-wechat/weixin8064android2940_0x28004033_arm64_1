package o51;

/* loaded from: classes8.dex */
public class p implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f316599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316600e;

    public p(z zVar, f fVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316599d = fVar;
        this.f316600e = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        this.f316599d.a();
        this.f316600e.n(this);
    }
}
