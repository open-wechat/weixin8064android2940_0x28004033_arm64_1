package qd5;

/* loaded from: classes15.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ld5.e f335719d;

    /* renamed from: e */
    public final /* synthetic */ f f335720e;

    public e(f fVar, ld5.e eVar) {
        this.f335720e = fVar;
        this.f335719d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f335720e;
        ld5.b bVar = fVar.f335722a;
        if (bVar == null || fVar.f335723b) {
            return;
        }
        bVar.a(this.f335719d);
        fVar.f335723b = true;
    }
}
