package c43;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import lk0.a0;
import pk0.j0;
import pk0.k0;
import pk0.l0;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f19518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19519e;

    public c(g gVar, int i16) {
        this.f19518d = gVar;
        this.f19519e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var;
        g view = this.f19518d;
        view.f19525f.setOnFrameAvailableListener(view);
        a0 a0Var = (a0) view.f19523d;
        a0Var.getClass();
        o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("onCanvasViewCreated id[");
        int i16 = this.f19519e;
        sb6.append(i16);
        sb6.append(']');
        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", sb6.toString(), null);
        j0 j0VarN = a0Var.n();
        if (j0VarN == null || (l0Var = j0VarN.f327890m) == null) {
            return;
        }
        k0 k0VarB = l0Var.b(i16, null, null, view);
        if (k0VarB.f327905b.length() > 0) {
            a0Var.k(k0VarB);
        }
    }
}
