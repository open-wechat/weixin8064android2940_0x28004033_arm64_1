package xc5;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f422487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f422488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f422489f;

    public c0(d0 d0Var, i iVar, h hVar) {
        this.f422489f = d0Var;
        this.f422487d = iVar;
        this.f422488e = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((s) this.f422487d).call();
            if (this.f422488e != null) {
                this.f422489f.f422492b.post(new b0(this));
            }
        } catch (Exception unused) {
        }
    }
}
