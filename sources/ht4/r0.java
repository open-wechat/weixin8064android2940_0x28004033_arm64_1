package ht4;

/* loaded from: classes10.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f264833d;

    /* renamed from: e */
    public final /* synthetic */ Object f264834e;

    /* renamed from: f */
    public final /* synthetic */ t0 f264835f;

    public r0(t0 t0Var, Object obj, Object obj2) {
        this.f264835f = t0Var;
        this.f264833d = obj;
        this.f264834e = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f264835f.h(this.f264833d, this.f264834e);
    }
}
