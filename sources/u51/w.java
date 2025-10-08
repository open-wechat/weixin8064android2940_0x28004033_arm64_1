package u51;

/* loaded from: classes14.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f370047d;

    /* renamed from: e */
    public final /* synthetic */ String f370048e;

    /* renamed from: f */
    public final /* synthetic */ y f370049f;

    /* renamed from: g */
    public final /* synthetic */ z f370050g;

    public w(z zVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, y yVar) {
        this.f370050g = zVar;
        this.f370047d = lVar;
        this.f370048e = str;
        this.f370049f = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ot4.d.b(new v(this), "stopScanServices");
    }
}
