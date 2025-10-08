package dz0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f217166d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217167e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217168f;

    /* renamed from: g, reason: collision with root package name */
    public int f217169g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rt.h0 f217170h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f217171i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217172m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f217173n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(rt.h0 h0Var, String str, kotlin.jvm.internal.c0 c0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f217170h = h0Var;
        this.f217171i = str;
        this.f217172m = c0Var;
        this.f217173n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f9(this.f217170h, this.f217171i, this.f217172m, this.f217173n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217169g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rt.h0 h0Var = this.f217170h;
            this.f217166d = h0Var;
            String str = this.f217171i;
            this.f217167e = str;
            kotlin.jvm.internal.c0 c0Var = this.f217172m;
            this.f217168f = c0Var;
            this.f217169g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ((com.tencent.mm.modelavatar.l0) h0Var).a(str, new d9(c0Var, str, this.f217173n, rVar));
            rVar.l(new e9(c0Var));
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
