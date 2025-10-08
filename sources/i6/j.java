package i6;

import java.util.concurrent.Executor;

/* loaded from: classes15.dex */
public class j implements h {

    /* renamed from: a */
    public final /* synthetic */ n f267150a;

    /* renamed from: b */
    public final /* synthetic */ h f267151b;

    /* renamed from: c */
    public final /* synthetic */ Executor f267152c;

    public j(m mVar, n nVar, h hVar, Executor executor, g gVar) {
        this.f267150a = nVar;
        this.f267151b = hVar;
        this.f267152c = executor;
    }

    @Override // i6.h
    public Object a(m mVar) {
        h hVar = this.f267151b;
        Executor executor = this.f267152c;
        n nVar = this.f267150a;
        try {
            executor.execute(new k(null, nVar, hVar, mVar));
        } catch (Exception e16) {
            nVar.a(new i(e16));
        }
        return null;
    }
}
