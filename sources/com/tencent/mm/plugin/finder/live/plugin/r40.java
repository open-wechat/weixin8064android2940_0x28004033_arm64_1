package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r40 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v40 f108057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.t f108058f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r40(v40 v40Var, qd2.t tVar, Continuation continuation) {
        super(2, continuation);
        this.f108057e = v40Var;
        this.f108058f = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r40(this.f108057e, this.f108058f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r40) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108056d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        qd2.t tVar = this.f108058f;
        v40 v40Var = this.f108057e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443644J;
            sf2.j5 j5Var = ((zd2.c6) v40Var.P0(zd2.c6.class)).f443668w;
            qd2.t tVar2 = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
            String str = tVar2 != null ? tVar2.f335634r : null;
            if (j16 == tVar.f335623d && kotlin.jvm.internal.o.b(str, tVar.f335634r)) {
                com.tencent.mm.sdk.platformtools.m2.j(v40Var.f108630s, "promoteIdHideByVisitor = " + j16 + ", newPromoteInfo.mPromoteId = " + tVar.f335623d + ", only update data", null);
                ((zd2.c6) v40Var.P0(zd2.c6.class)).Q3(tVar);
                return f0Var;
            }
            qd2.t tVar3 = tVar instanceof qd2.t ? tVar : null;
            int i17 = tVar3 != null ? tVar3.f335627h : 0;
            qd2.t tVar4 = tVar instanceof qd2.t ? tVar : null;
            v40Var.D = tVar4 != null ? new Long(tVar4.f335623d) : null;
            qd2.t tVar5 = tVar instanceof qd2.t ? tVar : null;
            v40Var.E = tVar5 != null ? tVar5.f335634r : null;
            com.tencent.mm.sdk.platformtools.m2.j(v40Var.f108630s, "[updatePromoteData] delay:" + i17, null);
            this.f108056d = 1;
            if (kotlinx.coroutines.j1.b(i17 * 1000, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ah0.v.V(new q40(v40Var, tVar));
        return f0Var;
    }
}
