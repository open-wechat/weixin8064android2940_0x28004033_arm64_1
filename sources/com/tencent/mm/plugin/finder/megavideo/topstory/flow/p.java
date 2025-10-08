package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.p1;
import urgen.ur_54A4.UR_720C;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114049d;

    /* renamed from: e, reason: collision with root package name */
    public Object f114050e;

    /* renamed from: f, reason: collision with root package name */
    public Object f114051f;

    /* renamed from: g, reason: collision with root package name */
    public Object f114052g;

    /* renamed from: h, reason: collision with root package name */
    public Object f114053h;

    /* renamed from: i, reason: collision with root package name */
    public long f114054i;

    /* renamed from: m, reason: collision with root package name */
    public int f114055m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f114056n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ pj0.r f114057o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u f114058p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ pr2 f114059q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f114060r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f114061s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(pj0.r rVar, u uVar, pr2 pr2Var, MegaVideoFlowLoader megaVideoFlowLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f114057o = rVar;
        this.f114058p = uVar;
        this.f114059q = pr2Var;
        this.f114060r = megaVideoFlowLoader;
        this.f114061s = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f114057o, this.f114058p, this.f114059q, this.f114060r, this.f114061s, continuation);
        pVar.f114056n = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        pr2 pr2Var;
        ArrayList arrayList;
        long j16;
        MegaVideoFlowLoader megaVideoFlowLoader;
        com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var;
        u uVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114055m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f114056n;
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            u uVar2 = this.f114058p;
            pr2 pr2Var2 = this.f114059q;
            e1 e1VarB = kotlinx.coroutines.l.b(x0Var, o0Var, null, new o(uVar2, pr2Var2, null), 2, null);
            ArrayList arrayList2 = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MegaVideoFlowLoader megaVideoFlowLoader2 = this.f114060r;
            a1 a1Var = megaVideoFlowLoader2.f113961f;
            if (a1Var != null) {
                int integer = pr2Var2.getInteger(5);
                bf2.a aVarK = ((ye2.r) a1Var).f435208a.k();
                aVarK.getClass();
                n53.w wVar = aVarK.f15055l;
                if (wVar != null) {
                    UR_720C.UR_EA00(((n53.x) wVar).getCppPointer(), "CgiMainFeedList", integer);
                }
            }
            this.f114056n = arrayList2;
            this.f114049d = megaVideoFlowLoader2;
            this.f114050e = pr2Var2;
            this.f114051f = uVar2;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var2 = this.f114061s;
            this.f114052g = n0Var2;
            this.f114053h = arrayList2;
            this.f114054i = jCurrentTimeMillis;
            this.f114055m = 1;
            Object objF = ((f1) e1VarB).f(this);
            if (objF == aVar) {
                return aVar;
            }
            pr2Var = pr2Var2;
            arrayList = arrayList2;
            j16 = jCurrentTimeMillis;
            megaVideoFlowLoader = megaVideoFlowLoader2;
            n0Var = n0Var2;
            uVar = uVar2;
            obj = objF;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f114054i;
            ArrayList arrayList3 = (ArrayList) this.f114053h;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var3 = (com.tencent.mm.plugin.finder.feed.model.internal.n0) this.f114052g;
            u uVar3 = (u) this.f114051f;
            pr2 pr2Var3 = (pr2) this.f114050e;
            MegaVideoFlowLoader megaVideoFlowLoader3 = (MegaVideoFlowLoader) this.f114049d;
            ResultKt.throwOnFailure(obj);
            uVar = uVar3;
            pr2Var = pr2Var3;
            megaVideoFlowLoader = megaVideoFlowLoader3;
            n0Var = n0Var3;
            arrayList = arrayList3;
        }
        c cVar = (c) obj;
        arrayList.add(cVar);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(uVar, arrayList, n0Var, false, 4, null);
        u.b(uVar, j16, pr2Var, cVar);
        megaVideoFlowLoader.f113968p = false;
        this.f114057o.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
