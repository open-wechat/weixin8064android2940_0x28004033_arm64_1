package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f113093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f113094f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(boolean z16, z0 z0Var, Continuation continuation) {
        super(2, continuation);
        this.f113093e = z16;
        this.f113094f = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f113093e, this.f113094f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113092d;
        boolean z16 = this.f113093e;
        z0 z0Var = this.f113094f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z16) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                q0 q0Var = new q0(z0Var, null);
                this.f113092d = 1;
                if (kotlinx.coroutines.l.g(f3Var, q0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zD = com.tencent.mm.plugin.finder.assist.n3.f96932a.d();
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "get lbs success", null);
        if (zD) {
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            z0.Q(z0Var, ((Number) c0Var.C3().f319907d).floatValue(), ((Number) c0Var.C3().f319908e).floatValue(), z16);
        } else {
            z0.S(z0Var);
            if (z16) {
                kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
                r0 r0Var = new r0(z0Var, null);
                this.f113092d = 2;
                if (kotlinx.coroutines.l.g(f3Var2, r0Var, this) == aVar) {
                    return aVar;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
