package pl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class g extends bm5.q {

    /* renamed from: e */
    public final /* synthetic */ rl5.j f328468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, bm5.h0 h0Var, rl5.j jVar) {
        super(h0Var);
        this.f328468e = jVar;
    }

    @Override // bm5.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f328468e.close();
        super.close();
    }
}
