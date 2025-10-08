package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.u05;
import wq4.ur1;

/* loaded from: classes.dex */
public final class ns extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112628d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112629e;

    /* renamed from: f, reason: collision with root package name */
    public int f112630f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zs f112631g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ur1 f112632h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns(zs zsVar, ur1 ur1Var, Continuation continuation) {
        super(2, continuation);
        this.f112631g = zsVar;
        this.f112632h = ur1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ns(this.f112631g, this.f112632h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ns) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        zs zsVar;
        u05 u05Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112630f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int integer = this.f112632h.getInteger(0);
            zsVar = this.f112631g;
            oh5.l lVarX = zsVar.X(integer);
            u05 u05Var2 = lVarX != null ? (u05) lVarX.f319908e : null;
            if (u05Var2 != null) {
                this.f112628d = zsVar;
                this.f112629e = u05Var2;
                this.f112630f = 1;
                Object objQ = zs.Q(zsVar, u05Var2, this);
                if (objQ == aVar) {
                    return aVar;
                }
                u05Var = u05Var2;
                obj = objQ;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u05Var = (u05) this.f112629e;
        zsVar = (zs) this.f112628d;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            zsVar.getClass();
            ah0.v.V(new zr(zsVar, u05Var));
        }
        return oh5.f0.f319900a;
    }
}
