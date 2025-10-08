package kb1;

/* loaded from: classes8.dex */
public abstract class q implements r {

    /* renamed from: a, reason: collision with root package name */
    public final r f288087a;

    public q(r rVar) {
        this.f288087a = rVar;
    }

    @Override // kb1.r
    public void a() {
        r rVar = this.f288087a;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // kb1.r
    public void c(int i16, String str) {
        r rVar = this.f288087a;
        if (rVar != null) {
            rVar.c(i16, str);
        }
    }

    @Override // kb1.r
    public void onCancel() {
        r rVar = this.f288087a;
        if (rVar != null) {
            rVar.onCancel();
        }
    }
}
