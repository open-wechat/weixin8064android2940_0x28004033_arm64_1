package vj;

import android.content.Context;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.qu;
import gf5.uu;
import gf5.vc0;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes9.dex */
public interface i9 extends bv4.m {
    static /* synthetic */ void f6(i9 i9Var, kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e eVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playWithCategory");
        }
        ((f74.k8) i9Var).sb(kb0Var, (i16 & 2) != 0 ? null : list, (i16 & 4) != 0 ? null : jxVar, (i16 & 8) != 0 ? null : nb0Var, eVar);
    }

    static void s8(i9 i9Var, Context context, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openSmartAssistant");
        }
        if ((i16 & 1) != 0) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        ((f74.k8) i9Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        c94.s sVarA = c94.s.f21088f.a(vc0.TingScene_Minimization);
        sVarA.j0(qu.HybridRouterBizTypeTingMusicChat);
        sVarA.o0("smart_assistant_page");
        uu uuVar = sVarA.f368716d;
        uuVar.f245127g = 1;
        uuVar.f245128h[4] = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isFromFloatBall", Boolean.TRUE);
        sVarA.g0(linkedHashMap);
        u01.b0 b0VarA = u01.d0.f368711d.a();
        if (b0VarA != null) {
            ((u01.d0) b0VarA).g0(sVarA, f74.y7.f227124d);
        }
    }
}
