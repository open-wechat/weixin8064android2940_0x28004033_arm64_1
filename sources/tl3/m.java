package tl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f365550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f365551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f365550e = str;
        this.f365551f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f365550e, this.f365551f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f365549d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f365549d = 1;
            obj = kotlinx.coroutines.l.g(p1.f293216c, new em3.c(this.f365550e, this.f365551f, null), this);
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
