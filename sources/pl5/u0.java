package pl5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class u0 implements n {

    /* renamed from: d */
    public final q0 f328626d;

    /* renamed from: e */
    public final tl5.l f328627e;

    /* renamed from: f */
    public final bm5.g f328628f;

    /* renamed from: g */
    public f0 f328629g;

    /* renamed from: h */
    public final w0 f328630h;

    /* renamed from: i */
    public final boolean f328631i;

    /* renamed from: m */
    public boolean f328632m;

    public u0(q0 q0Var, w0 w0Var, boolean z16) {
        this.f328626d = q0Var;
        this.f328630h = w0Var;
        this.f328631i = z16;
        this.f328627e = new tl5.l(q0Var, z16);
        s0 s0Var = new s0(this);
        this.f328628f = s0Var;
        s0Var.g(q0Var.D, TimeUnit.MILLISECONDS);
    }

    public void a() throws IOException {
        tl5.d dVar;
        sl5.d dVar2;
        tl5.l lVar = this.f328627e;
        lVar.f365749d = true;
        sl5.j jVar = lVar.f365747b;
        if (jVar != null) {
            synchronized (jVar.f357305d) {
                jVar.f357314m = true;
                dVar = jVar.f357315n;
                dVar2 = jVar.f357311j;
            }
            if (dVar != null) {
                dVar.cancel();
            } else if (dVar2 != null) {
                ql5.e.d(dVar2.f357277d);
            }
        }
    }

    public void b(o oVar) {
        synchronized (this) {
            if (this.f328632m) {
                throw new IllegalStateException("Already Executed");
            }
            this.f328632m = true;
        }
        this.f328627e.f365748c = xl5.k.f424770a.j("response.body().close()");
        this.f328629g.getClass();
        z zVar = this.f328626d.f328562d;
        t0 t0Var = new t0(this, oVar);
        synchronized (zVar) {
            ((ArrayDeque) zVar.f328663b).add(t0Var);
        }
        zVar.b();
    }

    public a1 c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f328626d.f328566h);
        arrayList.add(this.f328627e);
        arrayList.add(new tl5.a(this.f328626d.f328570o));
        q0 q0Var = this.f328626d;
        j jVar = q0Var.f328571p;
        arrayList.add(new rl5.b(jVar != null ? jVar.f328491d : q0Var.f328572q));
        arrayList.add(new sl5.a(this.f328626d));
        if (!this.f328631i) {
            arrayList.addAll(this.f328626d.f328567i);
        }
        arrayList.add(new tl5.c(this.f328631i));
        w0 w0Var = this.f328630h;
        f0 f0Var = this.f328629g;
        q0 q0Var2 = this.f328626d;
        a1 a1VarA = new tl5.i(arrayList, null, null, null, 0, w0Var, this, f0Var, q0Var2.E, q0Var2.F, q0Var2.G).a(w0Var, null, null, null);
        if (!this.f328627e.f365749d) {
            return a1VarA;
        }
        ql5.e.c(a1VarA);
        throw new IOException("Canceled");
    }

    public Object clone() {
        q0 q0Var = this.f328626d;
        u0 u0Var = new u0(q0Var, this.f328630h, this.f328631i);
        u0Var.f328629g = ((d0) q0Var.f328568m).f328449a;
        return u0Var;
    }

    public IOException d(IOException iOException) {
        if (!this.f328628f.j()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public String e() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f328627e.f365749d ? "canceled " : "");
        sb6.append(this.f328631i ? "web socket" : "call");
        sb6.append(" to ");
        sb6.append(this.f328630h.f328656a.n());
        return sb6.toString();
    }
}
