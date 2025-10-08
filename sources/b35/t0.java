package b35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class t0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final h2 f11819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f11820e;

    public t0(g1 g1Var, x25.x request, h2 searchFlow, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(searchFlow, "searchFlow");
        this.f11820e = g1Var;
        this.f11819d = searchFlow;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        LifecycleScope lifecycleScopeB3;
        if (uVar != null) {
            m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "onFTSSearchEnd " + uVar.f233127b.hashCode(), null);
            g1 g1Var = this.f11820e;
            Iterator it = g1Var.f11736f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                } else if (kotlin.jvm.internal.o.b((fs2.c) it.next(), uVar.f233127b)) {
                    z16 = true;
                    break;
                }
            }
            if ((z16 ? uVar : null) == null || uVar.f233128c != 0 || (lifecycleScopeB3 = g1Var.B3()) == null) {
                return;
            }
            us4.i.d(lifecycleScopeB3, null, new s0(this, uVar, null), 1, null);
        }
    }
}
