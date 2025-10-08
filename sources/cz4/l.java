package cz4;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f207176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f207177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z zVar, View view, Continuation continuation) {
        super(2, continuation);
        this.f207176e = zVar;
        this.f207177f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f207176e, this.f207177f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207175d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f207175d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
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
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        k kVar = new k(this.f207176e, this.f207177f, null);
        this.f207175d = 2;
        if (kotlinx.coroutines.l.g(f3Var, kVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
