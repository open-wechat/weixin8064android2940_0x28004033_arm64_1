package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f196129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f196130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1 f196131f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.x f196132g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f196133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(h2 h2Var, d1 d1Var, x25.x xVar, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f196130e = h2Var;
        this.f196131f = d1Var;
        this.f196132g = xVar;
        this.f196133h = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f196130e, this.f196131f, this.f196132g, this.f196133h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f196129d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = new a1(this.f196131f, this.f196132g, this.f196133h);
            this.f196129d = 1;
            if (this.f196130e.a(a1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
