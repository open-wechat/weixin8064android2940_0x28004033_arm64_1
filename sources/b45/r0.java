package b45;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class r0 implements es2.x {

    /* renamed from: d */
    public final /* synthetic */ u0 f12291d;

    public r0(u0 u0Var) {
        this.f12291d = u0Var;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        u0 u0Var = this.f12291d;
        t0 t0Var = new t0(u0Var, null);
        t0Var.f12339a = uVar.f233126a.f233111c;
        t0Var.f12340b = uVar.f233129d;
        List list = uVar.f233130e;
        t0Var.f12344f = list;
        if (list == null || list.size() == 0) {
            fs2.w wVar = new fs2.w();
            wVar.f233145e = "no_result\u200b";
            ArrayList arrayList = new ArrayList();
            t0Var.f12344f = arrayList;
            arrayList.add(wVar);
        }
        ((ArrayList) u0Var.f12368p).add(t0Var);
        u0Var.v();
    }
}
