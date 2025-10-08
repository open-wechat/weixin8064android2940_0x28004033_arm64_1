package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p40 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.t f107785e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v40 f107786f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p40(qd2.t tVar, v40 v40Var, Continuation continuation) {
        super(2, continuation);
        this.f107785e = tVar;
        this.f107786f = v40Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p40(this.f107785e, this.f107786f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p40) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107784d;
        v40 v40Var = this.f107786f;
        qd2.t tVar = this.f107785e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qd2.t tVar2 = tVar instanceof qd2.t ? tVar : null;
            int i17 = tVar2 != null ? tVar2.f335627h : 0;
            com.tencent.mm.sdk.platformtools.m2.j(v40Var.f108630s, "[addPromoteData] delay:" + i17, null);
            qd2.t tVar3 = tVar instanceof qd2.t ? tVar : null;
            v40Var.D = tVar3 != null ? new Long(tVar3.f335623d) : null;
            qd2.t tVar4 = tVar instanceof qd2.t ? tVar : null;
            v40Var.E = tVar4 != null ? tVar4.f335634r : null;
            this.f107784d = 1;
            if (kotlinx.coroutines.j1.b(i17 * 1000, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ah0.v.V(new o40(tVar, v40Var));
        return oh5.f0.f319900a;
    }
}
