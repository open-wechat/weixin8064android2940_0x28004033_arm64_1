package fk;

/* loaded from: classes8.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f229967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f229969f;

    public e1(q0 q0Var, j1 j1Var, String str) {
        this.f229969f = q0Var;
        this.f229967d = j1Var;
        this.f229968e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f229968e;
        q0 q0Var = this.f229969f;
        j1 j1Var = this.f229967d;
        if (j1Var == null) {
            q0Var.e().executeVoidScript(str, null);
            return;
        }
        k1 k1Var = new k1();
        k1Var.f230023a = System.currentTimeMillis();
        Object objExecuteScript = q0Var.e().executeScript(str, k1Var);
        k1.a(k1Var);
        j1Var.a(objExecuteScript != null ? objExecuteScript.toString() : null, k1Var);
    }
}
