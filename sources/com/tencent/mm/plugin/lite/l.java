package com.tencent.mm.plugin.lite;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f135259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qf5.k f135260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(qf5.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f135260e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f135260e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objS;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135259d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar = p.f135520a;
            m2.j("MicroMsg.LiteAppProcessProfileInit", "WxaRouter delegate await engineGroup", null);
            b10.y yVar = (b10.y) bv4.n0.c(b10.y.class);
            this.f135259d = 1;
            a10.s0 s0Var = (a10.s0) yVar;
            s0Var.ya();
            s0Var.ma().a(s0Var.f396s);
            q2 q2Var = s0Var.f387g;
            if (q2Var == null || (objS = ((b3) q2Var).S(this)) != aVar) {
                objS = f0Var;
            }
            if (objS == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        qf5.k kVar = this.f135260e;
        if (kVar != null) {
            kVar.a();
        }
        return f0Var;
    }
}
