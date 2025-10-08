package kf1;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f289042d;

    /* renamed from: e */
    public final /* synthetic */ String f289043e;

    /* renamed from: f */
    public final /* synthetic */ String f289044f;

    /* renamed from: g */
    public final /* synthetic */ long f289045g;

    /* renamed from: h */
    public final /* synthetic */ String f289046h;

    /* renamed from: i */
    public final /* synthetic */ boolean f289047i;

    /* renamed from: m */
    public final /* synthetic */ long f289048m;

    /* renamed from: n */
    public final /* synthetic */ u0 f289049n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str, String str2, long j16, String str3, boolean z16, long j17, u0 u0Var, Continuation continuation) {
        super(2, continuation);
        this.f289043e = str;
        this.f289044f = str2;
        this.f289045g = j16;
        this.f289046h = str3;
        this.f289047i = z16;
        this.f289048m = j17;
        this.f289049n = u0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f289043e, this.f289044f, this.f289045g, this.f289046h, this.f289047i, this.f289048m, this.f289049n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289042d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289042d = 1;
                ((BizAudioFlutterActivity) aVar3).Q6(this);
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
        String str = this.f289043e;
        sb6.append(str);
        sb6.append(", path: ");
        String str2 = this.f289044f;
        sb6.append(str2);
        sb6.append(", scene: ");
        long j16 = this.f289045g;
        sb6.append(j16);
        sb6.append(", sceneNote: ");
        String str3 = this.f289046h;
        sb6.append(str3);
        sb6.append(", noReLaunch: ");
        boolean z17 = this.f289047i;
        sb6.append(z17);
        sb6.append(", debugMode: ");
        long j17 = this.f289048m;
        sb6.append(j17);
        m2.j("FlutterBizAudioInteractPlugin", sb6.toString(), null);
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
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f289049n.a(), w0Var);
        return f0Var;
    }
}
