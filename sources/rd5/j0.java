package rd5;

/* loaded from: classes11.dex */
public class j0 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f344514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f344515b;

    public j0(t0 t0Var, boolean z16) {
        this.f344515b = t0Var;
        this.f344514a = z16;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        de5.l lVar = (de5.l) obj;
        this.f344515b.f344543c.a(lVar, this.f344514a);
        return lVar;
    }
}
