package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430996d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430997e;

    /* renamed from: f, reason: collision with root package name */
    public int f430998f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k8 f430999g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f431000h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k92.b f431001i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(k8 k8Var, int i16, k92.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f430999g = k8Var;
        this.f431000h = i16;
        this.f431001i = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j8(this.f430999g, this.f431000h, this.f431001i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430998f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k8 k8Var = this.f430999g;
            this.f430996d = k8Var;
            k92.b bVar = this.f431001i;
            this.f430997e = bVar;
            this.f430998f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            String str = k8Var.f431092m;
            StringBuilder sb6 = new StringBuilder("startPlay, count:");
            int i17 = this.f431000h;
            sb6.append(i17);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (v0Var != null) {
                String strI = com.tencent.mm.vfs.w6.i(bVar.f287809a, false);
                i8 i8Var = new i8(c0Var, k8Var, i17, rVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "setInteractiveGiftEffect " + strI, null);
                v0Var.f221499r.t(new ei0.r(v0Var, strI, i8Var));
            }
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
