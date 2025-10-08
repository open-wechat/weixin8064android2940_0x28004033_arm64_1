package rd5;

/* loaded from: classes11.dex */
public class w implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f344546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f344547b;

    public w(t0 t0Var, boolean z16) {
        this.f344547b = t0Var;
        this.f344546a = z16;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        de5.l lVar = (de5.l) obj;
        this.f344547b.f344543c.a(lVar, this.f344546a);
        return lVar;
    }
}
