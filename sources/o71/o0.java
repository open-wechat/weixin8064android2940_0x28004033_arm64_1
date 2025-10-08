package o71;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f317040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f317041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m71.h f317042f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f317043g;

    public o0(p0 p0Var, String str, String str2, m71.h hVar) {
        this.f317043g = p0Var;
        this.f317040d = str;
        this.f317041e = str2;
        this.f317042f = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*m71.a*/.z(this.f317040d, this.f317041e, this.f317042f);
    }
}
