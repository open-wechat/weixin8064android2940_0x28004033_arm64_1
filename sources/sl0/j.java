package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f357132d;

    /* renamed from: e, reason: collision with root package name */
    public int f357133e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f357134f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f357135g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f357136h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f357137i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f357138m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.p pVar, String str, long j16, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f357135g = pVar;
        this.f357136h = str;
        this.f357137i = j16;
        this.f357138m = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f357135g, this.f357136h, this.f357137i, this.f357138m, continuation);
        jVar.f357134f = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357133e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f357134f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f357132d = jCurrentTimeMillis;
            this.f357133e = 1;
            if (this.f357135g.invoke(x0Var, this) == aVar) {
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f357132d;
            ResultKt.throwOnFailure(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str = m.f357159q;
        StringBuilder sb6 = new StringBuilder("Launch End[");
        String str2 = this.f357136h;
        sb6.append(str2);
        sb6.append("] total cost:");
        long j17 = this.f357137i;
        sb6.append(jCurrentTimeMillis2 - j17);
        sb6.append(" post cost:");
        sb6.append(j16 - j17);
        sb6.append(" exec cost:");
        sb6.append(jCurrentTimeMillis2 - j16);
        m2.j("MicroMsg.Camera.Coroutines", sb6.toString(), null);
        this.f357138m.o(str2, jCurrentTimeMillis2 - j17);
        return oh5.f0.f319900a;
    }
}
