package nm4;

import android.graphics.Rect;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.tools.j0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Iterator;
import pk0.n0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f312785d;

    public o(r rVar) {
        this.f312785d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        r rVar = this.f312785d;
        Iterator it = ((ArrayList) k8VarKa.e6("gh_25d9ac85a4bc", ((Number) ((oh5.n) rVar.f312791g).getValue()).intValue())).iterator();
        while (it.hasNext()) {
            rn0.q qVarU = rn0.q.u(((i8) it.next()).X1());
            j0 j0Var = qVarU != null ? (j0) qVarU.x(j0.class) : null;
            if ((j0Var != null ? j0Var.f181270c : null) != null && j0Var.f181269b != null) {
                String frameSetName = j0Var.f181270c;
                kotlin.jvm.internal.o.f(frameSetName, "frameSetName");
                String mbCardData = j0Var.f181269b;
                kotlin.jvm.internal.o.f(mbCardData, "mbCardData");
                rVar.ma(frameSetName, mbCardData, new Rect(0, 0, rVar.aa(), 0), n0.f327925d);
            }
        }
    }
}
