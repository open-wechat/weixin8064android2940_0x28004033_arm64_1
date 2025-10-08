package b35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class c0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final h2 f11707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f11708e;

    public c0(r0 r0Var, x25.x request, h2 searchFlow, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(searchFlow, "searchFlow");
        this.f11708e = r0Var;
        this.f11707d = searchFlow;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        LifecycleScope lifecycleScopeB3;
        if (uVar != null) {
            m2.j("MicroMsg.SelectContactAddressBookSearchUIC", "onFTSSearchEnd " + uVar.f233127b.hashCode(), null);
            r0 r0Var = this.f11708e;
            Iterator it = r0Var.f11808f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                } else if (kotlin.jvm.internal.o.b((fs2.c) it.next(), uVar.f233127b)) {
                    z16 = true;
                    break;
                }
            }
            if ((z16 ? uVar : null) == null || uVar.f233128c != 0 || (lifecycleScopeB3 = r0Var.B3()) == null) {
                return;
            }
            us4.i.d(lifecycleScopeB3, null, new b0(this, uVar, null), 1, null);
        }
    }
}
