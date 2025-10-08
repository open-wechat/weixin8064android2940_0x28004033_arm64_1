package sz2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n1 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.h2 f359934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f359935e;

    public n1(u1 u1Var, x25.x request, kotlinx.coroutines.flow.h2 searchFlow, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(searchFlow, "searchFlow");
        this.f359935e = u1Var;
        this.f359934d = searchFlow;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        LifecycleScope lifecycleScopeB3;
        if (uVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", "onFTSSearchEnd " + uVar.f233127b.hashCode(), null);
            u1 u1Var = this.f359935e;
            Iterator it = u1Var.f359989e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                } else if (kotlin.jvm.internal.o.b((fs2.c) it.next(), uVar.f233127b)) {
                    z16 = true;
                    break;
                }
            }
            if ((z16 ? uVar : null) == null || uVar.f233128c != 0 || (lifecycleScopeB3 = u1Var.B3()) == null) {
                return;
            }
            us4.i.d(lifecycleScopeB3, null, new m1(this, uVar, null), 1, null);
        }
    }
}
