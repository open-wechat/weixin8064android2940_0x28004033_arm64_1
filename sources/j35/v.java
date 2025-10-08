package j35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class v implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final h2 f276585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f276586e;

    public v(d0 d0Var, x25.x request, h2 searchFlow, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(searchFlow, "searchFlow");
        this.f276586e = d0Var;
        this.f276585d = searchFlow;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        LifecycleScope lifecycleScopeB3;
        if (uVar != null) {
            m2.j("MicroMsg.SelectChatroomConversationSearchUIC", "onFTSSearchEnd " + uVar.f233127b.hashCode(), null);
            d0 d0Var = this.f276586e;
            Iterator it = d0Var.f276536e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                } else if (kotlin.jvm.internal.o.b((fs2.c) it.next(), uVar.f233127b)) {
                    z16 = true;
                    break;
                }
            }
            if ((z16 ? uVar : null) == null || uVar.f233128c != 0 || (lifecycleScopeB3 = d0Var.B3()) == null) {
                return;
            }
            us4.i.d(lifecycleScopeB3, null, new u(this, uVar, null), 1, null);
        }
    }
}
