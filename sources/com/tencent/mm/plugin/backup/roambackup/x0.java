package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f87499d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f87500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f87501f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f87501f = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x0 x0Var = new x0(this.f87501f, continuation);
        x0Var.f87500e = obj;
        return x0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f87499d;
        o1 o1Var = this.f87501f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f87500e;
            m2.j(o1Var.f87245d, "[detachFlutterInstance] instance=" + o1Var.f87249h + ", isAttached=" + o1Var.f87248g, null);
            bd0.p1 p1Var = o1Var.f87249h;
            if (p1Var != null) {
                if (o1Var.f87248g) {
                    if (p1Var != null) {
                        this.f87499d = 1;
                        if (p1Var.h(x0Var, this) == aVar) {
                            return aVar;
                        }
                    }
                }
                o1Var.f87249h = null;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        o1Var.f87248g = false;
        o1Var.f87249h = null;
        return oh5.f0.f319900a;
    }
}
