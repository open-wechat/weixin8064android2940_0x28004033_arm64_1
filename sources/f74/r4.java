package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f226938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f226938e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f226938e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226937d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (!t4.f226983f) {
            v4.e("waitForPluginAttached: not attached, delay 50ms", "TingFlutterPluginHelperImpl");
            this.f226937d = 1;
            if (kotlinx.coroutines.j1.b(50L, this) == aVar) {
                return aVar;
            }
        }
        v4.e("waitForPluginAttached: attached", "TingFlutterPluginHelperImpl");
        di5.a aVar2 = this.f226938e;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
