package rq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f348581d;

    public n(o oVar) {
        this.f348581d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f348581d.f348589h;
        if (f0Var != null) {
            m2.j("MicroMsg.EngineGroupMemReporter", "recordAvgMem", null);
            f0Var.b(new e0(f0Var));
        }
    }
}
