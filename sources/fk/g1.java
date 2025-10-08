package fk;

/* loaded from: classes8.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f229987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f229990g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f229991h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f229992i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q0 f229993m;

    public g1(q0 q0Var, j1 j1Var, int i16, String str, String str2, String str3, String str4) {
        this.f229993m = q0Var;
        this.f229987d = j1Var;
        this.f229988e = i16;
        this.f229989f = str;
        this.f229990g = str2;
        this.f229991h = str3;
        this.f229992i = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f229990g;
        q0 q0Var = this.f229993m;
        j1 j1Var = this.f229987d;
        if (j1Var == null) {
            q0Var.e().executeVoidScript(this.f229989f, q0.a(q0Var, str), 0, this.f229991h, this.f229992i, this.f229988e, null);
            return;
        }
        k1 k1Var = new k1();
        k1Var.f230025c = this.f229988e;
        k1Var.f230023a = System.currentTimeMillis();
        try {
            Object objExecuteScript = q0Var.e().executeScript(this.f229989f, q0.a(q0Var, str), 0, this.f229991h, this.f229992i, this.f229988e, k1Var);
            k1.a(k1Var);
            j1Var.a(objExecuteScript != null ? objExecuteScript.toString() : null, k1Var);
        } catch (Throwable th6) {
            k1.a(k1Var);
            j1Var.a(null, k1Var);
            throw th6;
        }
    }
}
