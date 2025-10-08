package hv1;

/* loaded from: classes10.dex */
public abstract class n extends pm0.c implements r {
    public n(int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(0, 0, 0, 0, (i17 & 1) != 0 ? 1 : i16, 1);
    }

    @Override // hv1.r
    public void a() {
        Object obj = this.f328715g;
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // hv1.r
    public void b(boolean z16) {
        Object obj = this.f328715g;
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            rVar.b(z16);
        }
    }

    @Override // hv1.r
    public void d(ou4.j jVar) {
        Object obj = this.f328715g;
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            rVar.d(jVar);
        }
    }

    @Override // hv1.r
    public void e() {
        Object obj = this.f328715g;
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            rVar.e();
        }
    }
}
