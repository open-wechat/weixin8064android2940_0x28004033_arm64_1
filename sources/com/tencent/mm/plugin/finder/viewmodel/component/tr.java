package com.tencent.mm.plugin.finder.viewmodel.component;

import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class tr extends s65.o3 {

    /* renamed from: a */
    public final WeakReference f127940a;

    /* renamed from: b */
    public long f127941b;

    public tr(WeakReference rUIC) {
        kotlin.jvm.internal.o.g(rUIC, "rUIC");
        this.f127940a = rUIC;
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        cs csVar;
        com.tencent.mm.sdk.platformtools.m2.j("FinderNegativeFeedBackUIC", "onRefreshBegin refreshType=" + i16 + ",extInfo=" + aVar + ",loaderId=" + this.f127941b, null);
        boolean z17 = false;
        if (aVar != null) {
            if (aVar.f296476a == this.f127941b) {
                z17 = true;
            }
        }
        if (z17 || (csVar = (cs) this.f127940a.get()) == null) {
            return;
        }
        csVar.E3("onRefreshBegin_" + i16);
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        l75.a aVar;
        Object next;
        kotlin.jvm.internal.o.g(reason, "reason");
        cs csVar = (cs) this.f127940a.get();
        if (csVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderNegativeFeedBackUIC", "onRefreshEnd actionType=" + reason.f352588a + ",cur TabType=" + csVar.B3() + ",loaderId=" + this.f127941b, null);
        to2.l lVar = (to2.l) d05.u.f207372a.e(dz0.w6.class).a(to2.l.class);
        long j16 = this.f127941b;
        HashSet hashSet = lVar.f366272e;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((l75.a) next).f296476a == j16) {
                        break;
                    }
                }
            }
            aVar = (l75.a) next;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            HashSet hashSet2 = lVar.f366272e;
            if (hashSet2 != null) {
                ah0.v.b0(hashSet2, new to2.k(j16));
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderCgiEndVM", "remove ext info id=" + j16 + '!', null);
        }
        if (aVar != null) {
            csVar.E3("onCgiEnd_" + this.f127941b);
        }
    }
}
