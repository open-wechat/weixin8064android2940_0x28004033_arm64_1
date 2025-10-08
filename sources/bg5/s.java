package bg5;

/* loaded from: classes6.dex */
public class s implements com.tencent.xweb.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.xweb.pinus.sdk.q f15797a;

    public s(com.tencent.xweb.pinus.sdk.q qVar) {
        this.f15797a = qVar;
    }

    @Override // com.tencent.xweb.l0
    public void a() {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.r rVar = (com.tencent.xweb.pinus.sdk.r) this.f15797a;
        rVar.getClass();
        try {
            synchronized (rVar) {
                j0Var = rVar.f204457b;
                if (j0Var == null) {
                    j0Var = new gg5.j0(rVar.f204456a, "proceed", new Class[0]);
                    rVar.f204457b = j0Var;
                }
            }
            j0Var.b(new Object[0]);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Override // com.tencent.xweb.l0
    public void cancel() {
        ((com.tencent.xweb.pinus.sdk.r) this.f15797a).a();
    }
}
