package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f348070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f348071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f348072g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f348073h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(k9 k9Var, boolean z16, boolean z17, boolean z18, Continuation continuation) {
        super(2, continuation);
        this.f348070e = k9Var;
        this.f348071f = z16;
        this.f348072g = z17;
        this.f348073h = z18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j9(this.f348070e, this.f348071f, this.f348072g, this.f348073h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348069d;
        k9 k9Var = this.f348070e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = k9Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348069d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.f348071f && this.f348072g) {
            k9Var.C3().R3(this.f348073h);
        }
        return oh5.f0.f319900a;
    }
}
