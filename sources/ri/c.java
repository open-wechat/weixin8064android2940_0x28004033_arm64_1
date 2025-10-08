package ri;

import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.mm.matrix.o0;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class c extends g0 implements qi.d {

    /* renamed from: e */
    public ni.e f346008e;

    /* renamed from: f */
    public long f346009f;

    /* renamed from: g */
    public final boolean f346010g;

    public c(li.c cVar) {
        this.f346009f = cVar.f298244a != null ? ((o0) r0).a("clicfg_matrix_trace_evil_method_threshold", 700) : 700;
        this.f346010g = cVar.f298245b;
    }

    @Override // qi.d
    public void b(String str, long j16, long j17) {
        long j18 = (j17 - j16) / 1000000;
        try {
            if (j18 >= this.f346009f) {
                long[] jArrCopyData = AppMethodBeat.getInstance().copyData(this.f346008e);
                vi.g.a().post(new b(com.tencent.matrix.lifecycle.owners.f0.f34152u, com.tencent.matrix.lifecycle.owners.f0.f34153v, jArrCopyData, j18, j17));
            }
        } finally {
            this.f346008e.a();
        }
    }

    @Override // qi.d
    public void c(String str) {
        this.f346008e = AppMethodBeat.getInstance().maskIndex("EvilMethodTracer#dispatchBegin");
    }

    @Override // ri.g0
    public void d() {
        super.d();
        if (this.f346010g) {
            ni.k kVar = ni.k.f311530q;
            synchronized (kVar.f311537i) {
                ((HashMap) kVar.f311537i).put(this, new ni.g(this));
            }
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        if (this.f346010g) {
            ni.k.d(this);
        }
    }

    @Override // qi.d
    public boolean isValid() {
        return true;
    }
}
