package com.tencent.mm.plugin.mv.ui.uic;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f142432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v4 f142433f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c3 f142434g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f142435h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(kotlinx.coroutines.flow.j jVar, v4 v4Var, c3 c3Var, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f142432e = jVar;
        this.f142433f = v4Var;
        this.f142434g = c3Var;
        this.f142435h = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4(this.f142432e, this.f142433f, this.f142434g, this.f142435h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142431d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j4 j4Var = new j4(this.f142433f, this.f142434g, this.f142435h);
            this.f142431d = 1;
            if (this.f142432e.a(j4Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
