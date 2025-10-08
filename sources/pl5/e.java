package pl5;

/* loaded from: classes14.dex */
public class e extends bm5.p {

    /* renamed from: e */
    public final /* synthetic */ rl5.h f328453e;

    /* renamed from: f */
    public final /* synthetic */ f f328454f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, bm5.f0 f0Var, j jVar, rl5.h hVar) {
        super(f0Var);
        this.f328454f = fVar;
        this.f328453e = hVar;
    }

    @Override // bm5.p, bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f328454f.f328466e) {
            f fVar = this.f328454f;
            if (fVar.f328465d) {
                return;
            }
            fVar.f328465d = true;
            fVar.f328466e.getClass();
            super.close();
            this.f328453e.b();
        }
    }
}
