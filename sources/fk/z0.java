package fk;

/* loaded from: classes8.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f230185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230186f;

    public z0(q0 q0Var, String str, boolean z16) {
        this.f230186f = q0Var;
        this.f230184d = str;
        this.f230185e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f230186f;
        a aVar = (a) q0Var.f230072b;
        q1 q1Var = new q1(aVar.f229916a, aVar);
        aVar.h(new m1(q1Var, this.f230184d, this.f230185e), false);
        aVar.f229935t.add(new n1(q1Var));
        if (q0Var.f230078h != null) {
            com.tencent.mm.sdk.platformtools.m2.j(q0Var.f230071a, "waitForDebugger, restore Inspector console", null);
            q0Var.e().getGlobalObject().add("console", q0Var.f230078h);
            q0Var.f230079i = false;
        }
    }
}
