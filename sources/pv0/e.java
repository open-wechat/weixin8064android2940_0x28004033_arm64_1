package pv0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.t4;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f331065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t4 f331067f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f331068g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f331069h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, t4 t4Var, int i16, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f331066e = str;
        this.f331067f = t4Var;
        this.f331068g = i16;
        this.f331069h = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f331066e, this.f331067f, this.f331068g, this.f331069h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f331065d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = h.f331070a;
            String str = this.f331066e;
            t4 t4Var = this.f331067f;
            int i17 = this.f331068g;
            d dVar = new d(this.f331069h, null);
            this.f331065d = 1;
            if (f.a(fVar, str, t4Var, i17, dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
