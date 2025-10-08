package j52;

import android.view.View;
import java.util.Set;

/* loaded from: classes.dex */
public final class k5 extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ m5 f277076a;

    public k5(m5 m5Var) {
        this.f277076a = m5Var;
    }

    @Override // c75.p
    public float a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0.5f;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSelfLotteryHistoryResultUIC", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        c75.c cVar = item.f20381a;
        if ((cVar instanceof sf2.x2 ? (sf2.x2) cVar : null) != null) {
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            String strB3 = m5.B3(this.f277076a);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            z3Var.a(strB3, "", fx1.b.c(), "lottery_page_list", "");
        }
    }
}
