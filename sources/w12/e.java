package w12;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import nt0.kc;
import oh5.f0;
import vh5.l;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f388329d;

    /* renamed from: e, reason: collision with root package name */
    public int f388330e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f388331f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f388332g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f388333h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f388334i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ws3 f388335m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, String str, long j17, ws3 ws3Var, Continuation continuation) {
        super(2, continuation);
        this.f388332g = j16;
        this.f388333h = str;
        this.f388334i = j17;
        this.f388335m = ws3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f388332g, this.f388333h, this.f388334i, this.f388335m, continuation);
        eVar.f388331f = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f388330e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f388331f;
            long jC = kc.c();
            m2.j("Finder.ActivityProfileUI", "preloadCampaignInfo start", null);
            d dVar = new d(this.f388332g, this.f388333h, this.f388334i, this.f388335m);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            y12.e eVar = new y12.e(dVar, (q2) f7257e.get(p2.f293217d), null, null, 12, null);
            this.f388329d = jC;
            this.f388330e = 1;
            if (iq1.l.h(eVar, this) == aVar) {
                return aVar;
            }
            j16 = jC;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f388329d;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("Finder.ActivityProfileUI", "preloadCampaignInfo end " + (kc.c() - j16), null);
        return f0.f319900a;
    }
}
