package v74;

import gf5.d00;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class w extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f380076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f380077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d00 f380078f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f380079g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, d00 d00Var, a aVar, Continuation continuation) {
        super(1, continuation);
        this.f380077e = zVar;
        this.f380078f = d00Var;
        this.f380079g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new w(this.f380077e, this.f380078f, this.f380079g, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((w) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380076d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d00 packageInfo = this.f380078f;
            kotlin.jvm.internal.o.f(packageInfo, "$packageInfo");
            a aVar2 = this.f380079g;
            this.f380076d = 1;
            z zVar = this.f380077e;
            zVar.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            if (aVar2 != null) {
                aVar2.f380033a = packageInfo;
            }
            kotlinx.coroutines.l.d(y0.b(), null, null, new j(zVar, packageInfo, aVar2, nVar, null), 3, null);
            obj = nVar.a();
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
