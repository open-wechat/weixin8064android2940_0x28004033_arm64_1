package oh3;

/* loaded from: classes7.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mh3.t f319806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f319807e;

    public r1(t1 t1Var, mh3.t tVar) {
        this.f319807e = t1Var;
        this.f319806d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f319807e.f319834e.remove(this.f319806d);
    }
}
