package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.extension.reddot.o2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.p1;
import urgen.ur_54A4.UR_720C;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114026d;

    /* renamed from: e, reason: collision with root package name */
    public Object f114027e;

    /* renamed from: f, reason: collision with root package name */
    public Object f114028f;

    /* renamed from: g, reason: collision with root package name */
    public Object f114029g;

    /* renamed from: h, reason: collision with root package name */
    public Object f114030h;

    /* renamed from: i, reason: collision with root package name */
    public long f114031i;

    /* renamed from: m, reason: collision with root package name */
    public int f114032m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f114033n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ pj0.r f114034o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u f114035p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ pr2 f114036q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f114037r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f114038s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(pj0.r rVar, u uVar, pr2 pr2Var, MegaVideoFlowLoader megaVideoFlowLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f114034o = rVar;
        this.f114035p = uVar;
        this.f114036q = pr2Var;
        this.f114037r = megaVideoFlowLoader;
        this.f114038s = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f114034o, this.f114035p, this.f114036q, this.f114037r, this.f114038s, continuation);
        mVar.f114033n = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        u uVar;
        pr2 pr2Var;
        long j16;
        MegaVideoFlowLoader megaVideoFlowLoader;
        com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114032m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f114033n;
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            u uVar2 = this.f114035p;
            pr2 pr2Var2 = this.f114036q;
            e1 e1VarB = kotlinx.coroutines.l.b(x0Var, o0Var, null, new l(uVar2, pr2Var2, null), 2, null);
            arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MegaVideoFlowLoader megaVideoFlowLoader2 = this.f114037r;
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
            this.f114033n = arrayList;
            this.f114026d = megaVideoFlowLoader2;
            this.f114027e = pr2Var2;
            this.f114028f = uVar2;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var2 = this.f114038s;
            this.f114029g = n0Var2;
            this.f114030h = arrayList;
            this.f114031i = jCurrentTimeMillis;
            this.f114032m = 1;
            Object objF = ((f1) e1VarB).f(this);
            if (objF == aVar) {
                return aVar;
            }
            uVar = uVar2;
            pr2Var = pr2Var2;
            obj = objF;
            j16 = jCurrentTimeMillis;
            megaVideoFlowLoader = megaVideoFlowLoader2;
            n0Var = n0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f114031i;
            ArrayList arrayList2 = (ArrayList) this.f114030h;
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var3 = (com.tencent.mm.plugin.finder.feed.model.internal.n0) this.f114029g;
            u uVar3 = (u) this.f114028f;
            pr2 pr2Var3 = (pr2) this.f114027e;
            MegaVideoFlowLoader megaVideoFlowLoader3 = (MegaVideoFlowLoader) this.f114026d;
            ResultKt.throwOnFailure(obj);
            uVar = uVar3;
            pr2Var = pr2Var3;
            megaVideoFlowLoader = megaVideoFlowLoader3;
            n0Var = n0Var3;
            arrayList = arrayList2;
        }
        c cVar = (c) obj;
        arrayList.add(cVar);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(uVar, arrayList, n0Var, false, 4, null);
        if (cVar.getErrType() == 0 && cVar.getErrCode() == 0) {
            o2.f99957a.d("fetchInit", megaVideoFlowLoader.f113969q);
        }
        u.b(uVar, j16, pr2Var, cVar);
        int integer2 = cVar.f113981b.getInteger(4);
        megaVideoFlowLoader.f113967o = integer2 >= 1 ? integer2 : 1;
        megaVideoFlowLoader.f(null);
        this.f114034o.b(pj0.u.f327774f);
        return oh5.f0.f319900a;
    }
}
