package am5;

import java.io.IOException;
import java.net.ProtocolException;
import pl5.a1;
import pl5.n;
import pl5.o;
import pl5.o0;
import pl5.u0;
import pl5.w0;

/* loaded from: classes14.dex */
public class b implements o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f4530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f4531e;

    public b(h hVar, w0 w0Var) {
        this.f4531e = hVar;
        this.f4530d = w0Var;
    }

    @Override // pl5.o
    public void a(n nVar, IOException iOException) {
        this.f4531e.c(iOException, null);
    }

    @Override // pl5.o
    public void d(n nVar, a1 a1Var) throws IOException {
        try {
            this.f4531e.a(a1Var);
            ((o0) ql5.a.f338032a).getClass();
            sl5.j jVar = ((u0) nVar).f328627e.f365747b;
            jVar.f();
            sl5.d dVarB = jVar.b();
            sl5.c cVar = new sl5.c(dVarB, true, dVarB.f357282i, dVarB.f357283j, jVar);
            try {
                this.f4531e.f4544b.getClass();
                this.f4531e.d("OkHttp WebSocket " + this.f4530d.f328656a.n(), cVar);
                jVar.b().f357278e.setSoTimeout(0);
                this.f4531e.e();
            } catch (Exception e16) {
                this.f4531e.c(e16, null);
            }
        } catch (ProtocolException e17) {
            this.f4531e.c(e17, a1Var);
            ql5.e.c(a1Var);
        }
    }
}
