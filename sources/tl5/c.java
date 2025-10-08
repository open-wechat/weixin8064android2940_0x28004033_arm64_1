package tl5;

import java.io.IOException;
import java.net.ProtocolException;
import pl5.a1;
import pl5.c1;
import pl5.l0;
import pl5.m0;
import pl5.w0;
import pl5.z0;

/* loaded from: classes14.dex */
public final class c implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f365726a;

    public c(boolean z16) {
        this.f365726a = z16;
    }

    @Override // pl5.m0
    public a1 a(l0 l0Var) throws IOException {
        a1 a1VarA;
        i iVar = (i) l0Var;
        d dVar = iVar.f365733c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        iVar.f365738h.getClass();
        w0 w0Var = iVar.f365736f;
        dVar.e(w0Var);
        boolean zB = h.b(w0Var.f328657b);
        sl5.j jVar = iVar.f365732b;
        if (zB) {
            w0Var.getClass();
        }
        dVar.d();
        z0 z0VarF = dVar.f(false);
        z0VarF.f328666a = w0Var;
        z0VarF.f328670e = jVar.b().f357279f;
        z0VarF.f328676k = jCurrentTimeMillis;
        z0VarF.f328677l = System.currentTimeMillis();
        a1 a1VarA2 = z0VarF.a();
        int i16 = a1VarA2.f328432f;
        if (i16 == 100) {
            z0 z0VarF2 = dVar.f(false);
            z0VarF2.f328666a = w0Var;
            z0VarF2.f328670e = jVar.b().f357279f;
            z0VarF2.f328676k = jCurrentTimeMillis;
            z0VarF2.f328677l = System.currentTimeMillis();
            a1VarA2 = z0VarF2.a();
            i16 = a1VarA2.f328432f;
        }
        if (this.f365726a && i16 == 101) {
            z0 z0Var = new z0(a1VarA2);
            z0Var.f328672g = ql5.e.f338038c;
            a1VarA = z0Var.a();
        } else {
            z0 z0Var2 = new z0(a1VarA2);
            z0Var2.f328672g = dVar.a(a1VarA2);
            a1VarA = z0Var2.a();
        }
        if ("close".equalsIgnoreCase(a1VarA.f328430d.a("Connection")) || "close".equalsIgnoreCase(a1VarA.b("Connection"))) {
            jVar.f();
        }
        if (i16 == 204 || i16 == 205) {
            c1 c1Var = a1VarA.f328436m;
            if (c1Var.a() > 0) {
                throw new ProtocolException("HTTP " + i16 + " had non-zero Content-Length: " + c1Var.a());
            }
        }
        return a1VarA;
    }
}
