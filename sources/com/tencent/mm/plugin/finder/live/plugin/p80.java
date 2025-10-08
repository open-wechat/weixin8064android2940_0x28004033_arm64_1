package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p80 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f107800d;

    /* renamed from: e */
    public final /* synthetic */ q80 f107801e;

    /* renamed from: f */
    public final /* synthetic */ String f107802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p80(q80 q80Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f107801e = q80Var;
        this.f107802f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p80 p80Var = new p80(this.f107801e, this.f107802f, continuation);
        p80Var.f107800d = obj;
        return p80Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p80 p80Var = (p80) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p80Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        lf0.g gVarB;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f107800d;
        q80 q80Var = this.f107801e;
        kotlinx.coroutines.q2 q2Var = q80Var.f107959y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        lf0.g gVar = new lf0.g(this.f107802f);
        int iOptInt = gVar.optInt("wxT");
        sh0.v vVar = sh0.v.f356151e;
        if (iOptInt == 2 && (gVarB = gVar.b("subtitle")) != null) {
            int iOptInt2 = gVarB.optInt("index_eng");
            int iOptInt3 = gVarB.optInt("index_chn");
            int iOptInt4 = gVarB.optInt("duration");
            String strOptString = gVarB.optString("chn");
            String strOptString2 = gVarB.optString("eng");
            md2.k4.f304092a.M2("FinderLiveSubtitlePlugin", "msg:\n " + gVarB + '}');
            kotlin.jvm.internal.o.d(strOptString);
            q80.t1(q80Var, strOptString, iOptInt3, iOptInt4, 1);
            kotlin.jvm.internal.o.d(strOptString2);
            q80.t1(q80Var, strOptString2, iOptInt2, iOptInt4, 2);
            ((zd2.f6) q80Var.P0(zd2.f6.class)).f443779h = true;
        }
        q80Var.f107959y = kotlinx.coroutines.l.b(x0Var, null, null, new o80(q80Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
