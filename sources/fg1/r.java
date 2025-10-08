package fg1;

/* loaded from: classes14.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f229015e;

    public r(t tVar, int i16) {
        this.f229015e = tVar;
        this.f229014d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zf1.b bVar = this.f229015e.f229027o;
        if (bVar != null) {
            ((jg1.c) bVar).a(this.f229014d);
        }
    }
}
