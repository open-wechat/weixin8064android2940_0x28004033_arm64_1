package fk;

/* loaded from: classes8.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f229978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229980f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f229981g;

    public f1(q0 q0Var, j1 j1Var, String str, String str2) {
        this.f229981g = q0Var;
        this.f229978d = j1Var;
        this.f229979e = str;
        this.f229980f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f229980f;
        String str2 = this.f229979e;
        q0 q0Var = this.f229981g;
        j1 j1Var = this.f229978d;
        if (j1Var == null) {
            q0Var.e().executeVoidScript(str2, q0.a(q0Var, str), 0, null);
            return;
        }
        k1 k1Var = new k1();
        k1Var.f230023a = System.currentTimeMillis();
        Object objExecuteScript = q0Var.e().executeScript(str2, q0.a(q0Var, str), 0, k1Var);
        k1.a(k1Var);
        j1Var.a(objExecuteScript != null ? objExecuteScript.toString() : null, k1Var);
    }
}
