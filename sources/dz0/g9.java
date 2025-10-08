package dz0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f217195d;

    /* renamed from: e */
    public final /* synthetic */ rt.h0 f217196e;

    /* renamed from: f */
    public final /* synthetic */ String f217197f;

    /* renamed from: g */
    public final /* synthetic */ boolean f217198g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(rt.h0 h0Var, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f217196e = h0Var;
        this.f217197f = str;
        this.f217198g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g9(this.f217196e, this.f217197f, this.f217198g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217195d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            f9 f9Var = new f9(this.f217196e, this.f217197f, c0Var, this.f217198g, null);
            this.f217195d = 1;
            obj = kotlinx.coroutines.l.g(f3Var, f9Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
