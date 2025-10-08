package c81;

/* loaded from: classes6.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f20664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f20666g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f20667h;

    public b2(h2 h2Var, String str, long j16, int i16, float f16) {
        this.f20667h = h2Var;
        this.f20663d = str;
        this.f20664e = j16;
        this.f20665f = i16;
        this.f20666g = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        h2 h2Var = this.f20667h;
        if (h2Var.f20709e == null || (vVar = h2Var.f20710f) == null || !vVar.c().f(42)) {
            return;
        }
        h2Var.f20709e.A(this.f20663d, this.f20664e, this.f20665f, this.f20666g);
    }
}
