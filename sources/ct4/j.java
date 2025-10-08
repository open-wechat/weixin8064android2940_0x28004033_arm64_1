package ct4;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import ph5.n0;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f205977d;

    /* renamed from: e, reason: collision with root package name */
    public Object f205978e;

    /* renamed from: f, reason: collision with root package name */
    public Object f205979f;

    /* renamed from: g, reason: collision with root package name */
    public Object f205980g;

    /* renamed from: h, reason: collision with root package name */
    public int f205981h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f205982i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f205983m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f205984n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f205985o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h0 h0Var, List list, z zVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f205982i = h0Var;
        this.f205983m = list;
        this.f205984n = zVar;
        this.f205985o = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f205982i, this.f205983m, this.f205984n, this.f205985o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205981h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = this.f205984n;
            String str = this.f205985o;
            h0 h0Var = this.f205982i;
            this.f205977d = h0Var;
            List list = this.f205983m;
            this.f205978e = list;
            this.f205979f = zVar;
            this.f205980g = str;
            this.f205981h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            r rVar2 = new r(n0.V0(list), zVar, str, new h(h0Var, new us4.n(rVar)), false, 16, null);
            rVar2.d();
            h0Var.f292782d = rVar2;
            rVar.l(new i(h0Var));
            obj = rVar.i();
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
