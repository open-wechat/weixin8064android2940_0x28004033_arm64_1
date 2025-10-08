package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f357106d;

    /* renamed from: e, reason: collision with root package name */
    public int f357107e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f357108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f357109g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f357110h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f357111i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f357112m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.p pVar, String str, long j16, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f357109g = pVar;
        this.f357110h = str;
        this.f357111i = j16;
        this.f357112m = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f357109g, this.f357110h, this.f357111i, this.f357112m, continuation);
        hVar.f357108f = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357107e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f357108f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f357106d = jCurrentTimeMillis;
            this.f357107e = 1;
            obj = this.f357109g.invoke(x0Var, this);
            if (obj == aVar) {
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f357106d;
            ResultKt.throwOnFailure(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str = m.f357159q;
        StringBuilder sb6 = new StringBuilder("Async End[");
        String str2 = this.f357110h;
        sb6.append(str2);
        sb6.append("] total cost:");
        long j17 = this.f357111i;
        sb6.append(jCurrentTimeMillis2 - j17);
        sb6.append(" post cost:");
        sb6.append(j16 - j17);
        sb6.append(" exec cost:");
        sb6.append(jCurrentTimeMillis2 - j16);
        m2.j("MicroMsg.Camera.Coroutines", sb6.toString(), null);
        this.f357112m.o(str2, jCurrentTimeMillis2 - j17);
        return obj;
    }
}
