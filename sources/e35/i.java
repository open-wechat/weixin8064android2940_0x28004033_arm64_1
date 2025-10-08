package e35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f218324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f218325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f218326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f218327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x25.x f218328h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h2 h2Var, HashMap map, k kVar, x25.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f218325e = h2Var;
        this.f218326f = map;
        this.f218327g = kVar;
        this.f218328h = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f218325e, this.f218326f, this.f218327g, this.f218328h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218324d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = new h(this.f218326f, this.f218327g, this.f218328h);
            this.f218324d = 1;
            if (this.f218325e.a(hVar, this) == aVar) {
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
