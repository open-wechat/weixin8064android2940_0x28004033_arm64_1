package f74;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f226713e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f226714f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f226715g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f226716h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f226717i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f226718m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v2 f226719n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(String str, String str2, long j16, String str3, boolean z16, long j17, v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f226713e = str;
        this.f226714f = str2;
        this.f226715g = j16;
        this.f226716h = str3;
        this.f226717i = z16;
        this.f226718m = j17;
        this.f226719n = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f226713e, this.f226714f, this.f226715g, this.f226716h, this.f226717i, this.f226718m, this.f226719n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226712d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f226712d = 1;
                ((TingFlutterActivity) aVar2).S6(this);
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("openWeApp appId: ");
        String str = this.f226713e;
        sb6.append(str);
        sb6.append(", path: ");
        String str2 = this.f226714f;
        sb6.append(str2);
        sb6.append(", scene: ");
        long j16 = this.f226715g;
        sb6.append(j16);
        sb6.append(", sceneNote: ");
        String str3 = this.f226716h;
        sb6.append(str3);
        sb6.append(", noReLaunch: ");
        boolean z17 = this.f226717i;
        sb6.append(z17);
        sb6.append(", debugMode: ");
        long j17 = this.f226718m;
        sb6.append(j17);
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", sb6.toString(), null);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = str;
        if (!(str2 == null || wk5.n0.K(str2))) {
            w0Var.f275960f = str2;
        }
        w0Var.f275967k = (int) j16;
        w0Var.f275954c = (int) j17;
        if (str3 != null && !wk5.n0.K(str3)) {
            z16 = false;
        }
        if (!z16) {
            w0Var.f275968l = str3;
        }
        w0Var.f275962g = z17;
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f226719n.a(), w0Var);
        return f0Var;
    }
}
