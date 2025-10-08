package c43;

import com.tencent.mm.sdk.platformtools.m2;
import j23.n;
import lk0.a0;
import pk0.j0;
import pk0.k0;
import pk0.l0;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f19516d;

    public a(g gVar) {
        this.f19516d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var;
        l0 l0Var2;
        k0 k0VarA;
        g gVar = this.f19516d;
        n nVar = gVar.f19523d;
        int i16 = gVar.f19532p;
        a0 a0Var = (a0) nVar;
        a0Var.getClass();
        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onCanvasViewDestroy id[" + i16 + ']', null);
        j0 j0VarN = a0Var.n();
        if (j0VarN != null && (l0Var2 = j0VarN.f327890m) != null && (k0VarA = l0Var2.a(i16)) != null) {
            a0Var.j(k0VarA);
        }
        j0 j0VarN2 = a0Var.n();
        if (j0VarN2 == null || (l0Var = j0VarN2.f327890m) == null) {
            return;
        }
    }
}
