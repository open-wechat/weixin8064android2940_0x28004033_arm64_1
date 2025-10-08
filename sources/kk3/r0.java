package kk3;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f290985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f290986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f290987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f290988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l0 f290989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Activity f290990i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(di5.l lVar, String str, int i16, l0 l0Var, Activity activity, Continuation continuation) {
        super(2, continuation);
        this.f290986e = lVar;
        this.f290987f = str;
        this.f290988g = i16;
        this.f290989h = l0Var;
        this.f290990i = activity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f290986e, this.f290987f, this.f290988g, this.f290989h, this.f290990i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f290985d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f290985d = 1;
            obj = this.f290986e.invoke(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m0 m0Var = (m0) obj;
        u0 u0Var = u0.f291005a;
        u0Var.h(this.f290990i, u0Var.c(this.f290987f, m0Var.f290957a, this.f290988g, m0Var.f290958b, this.f290989h.a()));
        return oh5.f0.f319900a;
    }
}
