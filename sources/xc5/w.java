package xc5;

/* loaded from: classes13.dex */
public class w extends zc5.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f422507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f422508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f422509f;

    public w(d0 d0Var, e eVar, g gVar) {
        this.f422509f = d0Var;
        this.f422507d = eVar;
        this.f422508e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f422508e;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            e eVar = this.f422507d;
            if (eVar != null) {
                eVar.c(jCurrentTimeMillis);
            }
            ((q) gVar).call();
            if (eVar != null) {
                eVar.b(gVar.f422496d);
            }
            if (eVar != null) {
                this.f422509f.f422492b.post(new v(this));
            }
        } catch (Exception unused) {
        }
    }
}
