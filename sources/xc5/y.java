package xc5;

/* loaded from: classes13.dex */
public class y extends zc5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f422511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f422512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f422513f;

    public y(d0 d0Var, j jVar, l lVar) {
        this.f422513f = d0Var;
        this.f422511d = jVar;
        this.f422512e = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f422512e;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            j jVar = this.f422511d;
            if (jVar != null) {
                jVar.c(jCurrentTimeMillis);
            }
            ((t) lVar).call();
            if (jVar != null) {
                jVar.b(lVar.f422497d);
            }
            if (jVar != null) {
                this.f422513f.f422492b.post(new x(this));
            }
        } catch (Exception unused) {
        }
    }
}
