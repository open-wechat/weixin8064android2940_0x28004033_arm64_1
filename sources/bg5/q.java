package bg5;

/* loaded from: classes6.dex */
public class q extends com.tencent.xweb.y {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.xweb.pinus.sdk.i f15795a;

    public q(com.tencent.xweb.pinus.sdk.i iVar) {
        this.f15795a = iVar;
    }

    @Override // com.tencent.xweb.z
    public void a() {
        com.tencent.xweb.pinus.sdk.i iVar = this.f15795a;
        if (iVar != null) {
            ((com.tencent.xweb.pinus.sdk.j) iVar).a();
        }
    }

    @Override // com.tencent.xweb.z
    public void b() {
        com.tencent.xweb.pinus.sdk.i iVar = this.f15795a;
        if (iVar != null) {
            ((com.tencent.xweb.pinus.sdk.j) iVar).b();
        }
    }

    @Override // com.tencent.xweb.y
    public void c(String str) {
        gg5.j0 j0Var;
        com.tencent.xweb.pinus.sdk.i iVar = this.f15795a;
        if (iVar != null) {
            com.tencent.xweb.pinus.sdk.j jVar = (com.tencent.xweb.pinus.sdk.j) iVar;
            jVar.getClass();
            try {
                synchronized (jVar) {
                    j0Var = jVar.f204439d;
                    if (j0Var == null) {
                        j0Var = new gg5.j0(jVar.f204436a, "confirm", String.class);
                        jVar.f204439d = j0Var;
                    }
                }
                j0Var.b(str);
            } catch (UnsupportedOperationException unused) {
            }
        }
    }
}
