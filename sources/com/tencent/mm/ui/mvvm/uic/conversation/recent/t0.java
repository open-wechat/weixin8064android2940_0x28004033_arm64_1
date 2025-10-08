package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class t0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final h2 f196193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f196194e;

    public t0(d1 d1Var, x25.x request, h2 searchFlow, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(searchFlow, "searchFlow");
        this.f196194e = d1Var;
        this.f196193d = searchFlow;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        LifecycleScope lifecycleScopeB3;
        if (uVar != null) {
            m2.j("MicroMsg.RecentConversationSearchUIC", "onFTSSearchEnd " + uVar.f233127b.hashCode(), null);
            d1 d1Var = this.f196194e;
            Iterator it = d1Var.f196141e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                } else if (kotlin.jvm.internal.o.b((fs2.c) it.next(), uVar.f233127b)) {
                    z16 = true;
                    break;
                }
            }
            if ((z16 ? uVar : null) == null || uVar.f233128c != 0 || (lifecycleScopeB3 = d1Var.B3()) == null) {
                return;
            }
            us4.i.d(lifecycleScopeB3, null, new s0(this, uVar, null), 1, null);
        }
    }
}
