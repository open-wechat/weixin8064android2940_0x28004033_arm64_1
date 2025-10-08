package v55;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f378878d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = c1.f378898a;
        r4 r4VarH = r4.H("Repairer");
        c1.f378900c = r4VarH;
        int iN = r4VarH != null ? r4VarH.n("RepairerConfig_Inner_Version_Int", 0) : 0;
        if (iN != 1) {
            r4 r4Var = c1.f378900c;
            if (r4Var != null) {
                r4Var.e();
            }
            r4 r4Var2 = c1.f378900c;
            if (r4Var2 != null) {
                r4Var2.d();
            }
            m2.j("MicroMsg.RepairerLogic", "diff version, clear all currentVersion:" + iN + " currentVersion:1", null);
        } else {
            m2.j("MicroMsg.RepairerLogic", "same version, currentVersion:1", null);
        }
        r4 r4Var3 = c1.f378900c;
        if (r4Var3 != null) {
            r4Var3.x("RepairerConfig_Inner_Version_Int", 1);
        }
        c1.f378901d.set(true);
        Iterator it = ((ConcurrentLinkedDeque) ((oh5.n) c1.f378902e).getValue()).iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) ((WeakReference) it.next()).get();
            if (t0Var != null) {
                t0Var.a();
            }
        }
        c1 c1Var2 = c1.f378898a;
        ((ConcurrentLinkedDeque) ((oh5.n) c1.f378902e).getValue()).clear();
        return oh5.f0.f319900a;
    }
}
