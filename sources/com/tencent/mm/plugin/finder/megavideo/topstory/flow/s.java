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
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114075d;

    /* renamed from: e, reason: collision with root package name */
    public Object f114076e;

    /* renamed from: f, reason: collision with root package name */
    public Object f114077f;

    /* renamed from: g, reason: collision with root package name */
    public Object f114078g;

    /* renamed from: h, reason: collision with root package name */
    public long f114079h;

    /* renamed from: i, reason: collision with root package name */
    public int f114080i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f114081m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ pj0.r f114082n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u f114083o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ pr2 f114084p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f114085q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f114086r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(pj0.r rVar, u uVar, pr2 pr2Var, MegaVideoFlowLoader megaVideoFlowLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f114082n = rVar;
        this.f114083o = uVar;
        this.f114084p = pr2Var;
        this.f114085q = megaVideoFlowLoader;
        this.f114086r = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f114082n, this.f114083o, this.f114084p, this.f114085q, this.f114086r, continuation);
        sVar.f114081m = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        u uVar;
        pr2 pr2Var;
        ArrayList arrayList;
        long j16;
        com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114080i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f114081m;
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            u uVar2 = this.f114083o;
            pr2 pr2Var2 = this.f114084p;
            e1 e1VarB = kotlinx.coroutines.l.b(x0Var, o0Var, null, new r(uVar2, pr2Var2, null), 2, null);
            ArrayList arrayList2 = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            a1 a1Var = this.f114085q.f113961f;
            if (a1Var != null) {
                int integer = pr2Var2.getInteger(5);
                bf2.a aVarK = ((ye2.r) a1Var).f435208a.k();
                aVarK.getClass();
                n53.w wVar = aVarK.f15055l;
                if (wVar != null) {
                    UR_720C.UR_EA00(((n53.x) wVar).getCppPointer(), "CgiMainFeedList", integer);
                }
            }
            this.f114081m = arrayList2;
            this.f114075d = pr2Var2;
            this.f114076e = uVar2;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var2 = this.f114086r;
            this.f114077f = n0Var2;
            this.f114078g = arrayList2;
            this.f114079h = jCurrentTimeMillis;
            this.f114080i = 1;
            Object objF = ((f1) e1VarB).f(this);
            if (objF == aVar) {
                return aVar;
            }
            uVar = uVar2;
            pr2Var = pr2Var2;
            obj = objF;
            arrayList = arrayList2;
            j16 = jCurrentTimeMillis;
            n0Var = n0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f114079h;
            ArrayList arrayList3 = (ArrayList) this.f114078g;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var3 = (com.tencent.mm.plugin.finder.feed.model.internal.n0) this.f114077f;
            u uVar3 = (u) this.f114076e;
            pr2 pr2Var3 = (pr2) this.f114075d;
            ResultKt.throwOnFailure(obj);
            uVar = uVar3;
            pr2Var = pr2Var3;
            n0Var = n0Var3;
            arrayList = arrayList3;
        }
        c cVar = (c) obj;
        arrayList.add(cVar);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(uVar, arrayList, n0Var, false, 4, null);
        u.b(uVar, j16, pr2Var, cVar);
        this.f114082n.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
