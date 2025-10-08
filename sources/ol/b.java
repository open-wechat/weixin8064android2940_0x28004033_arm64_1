package ol;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public Runnable f320395a;

    /* renamed from: b, reason: collision with root package name */
    public final f65.d f320396b;

    public b(Runnable runnable, f65.d dVar) {
        this.f320395a = runnable;
        this.f320396b = dVar;
    }

    @Override // f65.e
    public String a() {
        f65.d dVar = this.f320396b;
        if (!(dVar instanceof f65.c)) {
            return dVar.d();
        }
        f65.j jVar = f65.d.f226142a;
        return f65.i.a() instanceof f65.c ? f65.d.f226142a.f226161f : f65.i.a().d();
    }

    @Override // a65.a
    public Object call(Object obj) {
        m2.j("MicroMsg.FirstScreenArrangement", "FirstScreenArrangement tryConsumingWaitingQueue runnable %s, %s", this.f320395a, this.f320396b.d());
        try {
            Runnable runnable = this.f320395a;
            if (runnable != null) {
                runnable.run();
            } else {
                m2.e("MicroMsg.FirstScreenArrangement", "ERROR: FirstScreenArrangement gonna retry!", null);
            }
            return null;
        } finally {
            this.f320395a = null;
        }
    }
}
