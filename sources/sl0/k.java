package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f357141d;

    /* renamed from: e, reason: collision with root package name */
    public Object f357142e;

    /* renamed from: f, reason: collision with root package name */
    public Object f357143f;

    /* renamed from: g, reason: collision with root package name */
    public long f357144g;

    /* renamed from: h, reason: collision with root package name */
    public int f357145h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f357146i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f357147m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f357148n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f357149o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.p f357150p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, m mVar, long j16, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f357147m = str;
        this.f357148n = mVar;
        this.f357149o = j16;
        this.f357150p = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f357147m, this.f357148n, this.f357149o, this.f357150p, continuation);
        kVar.f357146i = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [kotlinx.coroutines.sync.d] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        x0 x0Var;
        long jCurrentTimeMillis;
        di5.p pVar;
        kotlinx.coroutines.sync.k kVar;
        String str;
        kotlinx.coroutines.sync.d dVar;
        Throwable th6;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357145h;
        m mVar = this.f357148n;
        String str2 = this.f357147m;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                x0Var = (x0) this.f357146i;
                jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = m.f357159q;
                m2.j("MicroMsg.Camera.Coroutines", "SyncLaunch Come In Launch[" + str2 + ']', null);
                kotlinx.coroutines.sync.d dVar2 = mVar.f357163p;
                this.f357146i = x0Var;
                this.f357141d = dVar2;
                this.f357142e = str2;
                pVar = this.f357150p;
                this.f357143f = pVar;
                this.f357144g = jCurrentTimeMillis;
                this.f357145h = 1;
                kVar = (kotlinx.coroutines.sync.k) dVar2;
                if (kVar.b(null, this) == aVar) {
                    return aVar;
                }
                str = str2;
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j16 = this.f357144g;
                    dVar = (kotlinx.coroutines.sync.d) this.f357146i;
                    try {
                        ResultKt.throwOnFailure(obj);
                        ((kotlinx.coroutines.sync.k) dVar).d(null);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String str4 = m.f357159q;
                        StringBuilder sb6 = new StringBuilder("SyncLaunch End[");
                        sb6.append(str2);
                        sb6.append("] total cost:");
                        long j17 = this.f357149o;
                        sb6.append(jCurrentTimeMillis2 - j17);
                        sb6.append(" post cost:");
                        sb6.append(j16 - j17);
                        sb6.append(" exec cost:");
                        sb6.append(jCurrentTimeMillis2 - j16);
                        m2.j("MicroMsg.Camera.Coroutines", sb6.toString(), null);
                        mVar.o(str2, jCurrentTimeMillis2 - j17);
                        return oh5.f0.f319900a;
                    } catch (Throwable th7) {
                        th6 = th7;
                        ((kotlinx.coroutines.sync.k) dVar).d(null);
                        throw th6;
                    }
                }
                jCurrentTimeMillis = this.f357144g;
                pVar = (di5.p) this.f357143f;
                str = (String) this.f357142e;
                ?? r122 = (kotlinx.coroutines.sync.d) this.f357141d;
                x0Var = (x0) this.f357146i;
                ResultKt.throwOnFailure(obj);
                kVar = r122;
            }
            String str5 = m.f357159q;
            m2.j("MicroMsg.Camera.Coroutines", "SyncLaunch Come In Launch Lock[" + str + ']', null);
            this.f357146i = kVar;
            this.f357141d = null;
            this.f357142e = null;
            this.f357143f = null;
            this.f357144g = jCurrentTimeMillis;
            this.f357145h = 2;
            if (pVar.invoke(x0Var, this) == aVar) {
                return aVar;
            }
            dVar = kVar;
            j16 = jCurrentTimeMillis;
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            String str42 = m.f357159q;
            StringBuilder sb62 = new StringBuilder("SyncLaunch End[");
            sb62.append(str2);
            sb62.append("] total cost:");
            long j172 = this.f357149o;
            sb62.append(jCurrentTimeMillis22 - j172);
            sb62.append(" post cost:");
            sb62.append(j16 - j172);
            sb62.append(" exec cost:");
            sb62.append(jCurrentTimeMillis22 - j16);
            m2.j("MicroMsg.Camera.Coroutines", sb62.toString(), null);
            mVar.o(str2, jCurrentTimeMillis22 - j172);
            return oh5.f0.f319900a;
        } catch (Throwable th8) {
            dVar = kVar;
            th6 = th8;
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            throw th6;
        }
    }
}
