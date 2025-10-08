package cp0;

import com.tencent.maas.base.MJID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import rq0.y8;

/* loaded from: classes6.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205099e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(pq0.a0 a0Var, i1 i1Var) {
        super(1);
        this.f205098d = a0Var;
        this.f205099e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJID segmentID = (MJID) obj;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = this.f205098d;
        pq0.r rVarK = a0Var.K(segmentID);
        if (rVarK != null) {
            pq0.i0.m(a0Var);
            pq0.i0.k(a0Var, rVarK);
            i1 i1Var = this.f205099e;
            kotlin.jvm.internal.o.g(i1Var, "<this>");
            pq0.a0 a0VarK4 = i1Var.k4();
            if (a0VarK4 != null) {
                pq0.a0 a0VarK42 = i1Var.k4();
                pq0.r rVarN = a0VarK42 != null ? a0VarK42.n() : null;
                pq0.j0 j0Var = rVarN instanceof pq0.j0 ? (pq0.j0) rVarN : null;
                if (j0Var != null && i1Var.E == null) {
                    kp0.f0 f0Var = new kp0.f0(i1Var.getContext(), j0Var);
                    i1Var.E = f0Var;
                    y8 y8VarG3 = i1Var.G3();
                    kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                    y8VarG3.g4(a0VarK4.u(j0Var), true);
                    i1Var.G3().I = 1;
                    f0Var.setOnAttached(kp0.b.f293376d);
                    f0Var.setOnTransitionSelected(new kp0.d(f0Var, i1Var, a0VarK4, j0Var));
                    f0Var.setOnApplyToAllButtonClicked(new kp0.f(f0Var, i1Var));
                    f0Var.setOnClosed(new kp0.h(i1Var, a0VarK4));
                    f0Var.setResult(Boolean.TRUE);
                    f0Var.H();
                    kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new kp0.i(i1Var, j0Var.o(), j0Var, f0Var, null), 3, null);
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    Iterator it = ((ArrayList) a0VarK4.f329777g.f329861i).iterator();
                    while (it.hasNext()) {
                        pq0.j0 j0Var2 = (pq0.j0) it.next();
                        MJID mjid = j0Var2.f329848b;
                        String strO = j0Var2.o();
                        if (strO == null) {
                            strO = "Blank";
                        }
                        concurrentHashMap.put(mjid, strO);
                    }
                    f0Var.I(new kp0.j(f0Var, i1Var), new kp0.l(f0Var, concurrentHashMap, i1Var, a0VarK4));
                    f0Var.setPanelResultListener(new kp0.m(f0Var, i1Var));
                    i1Var.b4(f0Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
