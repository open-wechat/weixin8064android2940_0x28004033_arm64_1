package b35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class s implements es2.x {

    /* renamed from: d */
    public final di5.l f11813d;

    /* renamed from: e */
    public final /* synthetic */ a0 f11814e;

    public s(a0 a0Var, di5.l handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f11814e = a0Var;
        this.f11813d = handler;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        List list;
        StringBuilder sb6 = new StringBuilder("onFTSSearchEnd ");
        sb6.append((uVar == null || (list = uVar.f233130e) == null) ? null : Integer.valueOf(list.size()));
        m2.j("MicroMsg.SelectContactRecommendUIC", sb6.toString(), null);
        if (uVar != null) {
            a0 a0Var = this.f11814e;
            if ((kotlin.jvm.internal.o.b(a0Var.f11687f, uVar.f233127b) || kotlin.jvm.internal.o.b(a0Var.f11688g, uVar.f233127b)) && uVar.f233128c == 0) {
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                ArrayList arrayList = new ArrayList(ph5.d0.q(resultList, 10));
                Iterator it = resultList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fs2.w) it.next()).f233145e);
                }
                this.f11813d.invoke(arrayList);
            }
        }
    }
}
