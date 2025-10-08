package com.tencent.mm.plugin.finder.live.plugin;

import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class cc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dc f106219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dc dcVar, Continuation continuation) {
        super(2, continuation);
        this.f106219d = dcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cc(this.f106219d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        cc ccVar = (cc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ccVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dc dcVar = this.f106219d;
        dcVar.f106361t.B3();
        d62.q qVar = (d62.q) dcVar.W0(d62.q.class);
        if (qVar != null) {
            f62.h hVar = qVar.f208383v;
            Iterator it = hVar.f226097e.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((c62.a) it.next()).f19814g instanceof xb) {
                    break;
                }
                i16++;
            }
            ArrayList arrayList = hVar.f226097e;
            ah0.v.a0(arrayList, f62.g.f226092d);
            TabLayout tabLayout = qVar.f208380s;
            if (i16 >= 0 && i16 < tabLayout.getTabCount()) {
                tabLayout.o(i16);
            }
            tabLayout.setVisibility(arrayList.size() <= 1 ? 8 : 0);
            f62.f fVar = qVar.f208384w;
            if (fVar != null) {
                fVar.notifyDataSetChanged();
            }
            qVar.A1();
            ((zd2.e0) qVar.P0(zd2.e0.class)).B3();
        }
        return oh5.f0.f319900a;
    }
}
