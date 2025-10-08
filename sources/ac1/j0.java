package ac1;

import com.tencent.mm.plugin.appbrand.page.h7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f2321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f2322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2323f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(h7 h7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f2322e = h7Var;
        this.f2323f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f2322e, this.f2323f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2321d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n0 n0Var = n0.f2346a;
            this.f2321d = 1;
            if (n0.a(n0Var, this.f2322e, this.f2323f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
