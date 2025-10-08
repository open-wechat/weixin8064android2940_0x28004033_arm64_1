package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11772g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r0 f11773h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x25.x f11774i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f11775m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h2 f11776n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(h2 h2Var, HashMap map, int i16, r0 r0Var, x25.x xVar, List list, h2 h2Var2, Continuation continuation) {
        super(2, continuation);
        this.f11770e = h2Var;
        this.f11771f = map;
        this.f11772g = i16;
        this.f11773h = r0Var;
        this.f11774i = xVar;
        this.f11775m = list;
        this.f11776n = h2Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f11770e, this.f11771f, this.f11772g, this.f11773h, this.f11774i, this.f11775m, this.f11776n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11769d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = new k0(this.f11771f, this.f11772g, this.f11773h, this.f11774i, this.f11775m, this.f11776n);
            this.f11769d = 1;
            if (this.f11770e.a(k0Var, this) == aVar) {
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
