package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431157d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431158e;

    /* renamed from: f, reason: collision with root package name */
    public Object f431159f;

    /* renamed from: g, reason: collision with root package name */
    public int f431160g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m1 f431161h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ th0.q f431162i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f431163m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f431164n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, th0.q qVar, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f431161h = m1Var;
        this.f431162i = qVar;
        this.f431163m = i16;
        this.f431164n = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f431161h, this.f431162i, this.f431163m, this.f431164n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431160g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m1 m1Var = this.f431161h;
            this.f431157d = m1Var;
            th0.q qVar = this.f431162i;
            this.f431158e = qVar;
            String str = this.f431164n;
            this.f431159f = str;
            this.f431160g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            com.tencent.mm.sdk.platformtools.m2.j(m1Var.f431229m, "startPlay", null);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            String strI = com.tencent.mm.vfs.w6.i(str, false);
            if (strI == null) {
                strI = "";
            }
            String strI2 = com.tencent.mm.vfs.w6.i(m1.f431228p + "PhysicalGiftV1", false);
            wm4.m0 m0Var = new wm4.m0(this.f431163m, strI, strI2 != null ? strI2 : "");
            k1 k1Var = new k1(c0Var, m1Var, rVar);
            qVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "setFallingGiftEffect " + m0Var, null);
            qVar.f221499r.t(new th0.j(qVar, m0Var, k1Var));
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
