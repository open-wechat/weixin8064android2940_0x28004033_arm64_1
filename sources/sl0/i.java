package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f357118d;

    /* renamed from: e, reason: collision with root package name */
    public Object f357119e;

    /* renamed from: f, reason: collision with root package name */
    public long f357120f;

    /* renamed from: g, reason: collision with root package name */
    public int f357121g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f357122h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f357123i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f357124m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f357125n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.p f357126o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, String str, long j16, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f357123i = mVar;
        this.f357124m = str;
        this.f357125n = j16;
        this.f357126o = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i iVar = new i(this.f357123i, this.f357124m, this.f357125n, this.f357126o, continuation);
        iVar.f357122h = obj;
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlinx.coroutines.sync.d] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        x0 x0Var;
        long jCurrentTimeMillis;
        di5.p pVar;
        kotlinx.coroutines.sync.k kVar;
        kotlinx.coroutines.sync.d dVar;
        Throwable th6;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357121g;
        m mVar = this.f357123i;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                x0Var = (x0) this.f357122h;
                jCurrentTimeMillis = System.currentTimeMillis();
                kotlinx.coroutines.sync.d dVar2 = mVar.f357163p;
                this.f357122h = x0Var;
                this.f357118d = dVar2;
                pVar = this.f357126o;
                this.f357119e = pVar;
                this.f357120f = jCurrentTimeMillis;
                this.f357121g = 1;
                kVar = (kotlinx.coroutines.sync.k) dVar2;
                if (kVar.b(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j16 = this.f357120f;
                    dVar = (kotlinx.coroutines.sync.d) this.f357122h;
                    try {
                        ResultKt.throwOnFailure(obj);
                        ((kotlinx.coroutines.sync.k) dVar).d(null);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String str = m.f357159q;
                        StringBuilder sb6 = new StringBuilder("cameraAsyncWithSync End[");
                        String str2 = this.f357124m;
                        sb6.append(str2);
                        sb6.append("] total cost:");
                        long j17 = this.f357125n;
                        sb6.append(jCurrentTimeMillis2 - j17);
                        sb6.append(" post cost:");
                        sb6.append(j16 - j17);
                        sb6.append(" exec cost:");
                        sb6.append(jCurrentTimeMillis2 - j16);
                        m2.j("MicroMsg.Camera.Coroutines", sb6.toString(), null);
                        mVar.o(str2, jCurrentTimeMillis2 - j17);
                        return obj;
                    } catch (Throwable th7) {
                        th6 = th7;
                        ((kotlinx.coroutines.sync.k) dVar).d(null);
                        throw th6;
                    }
                }
                jCurrentTimeMillis = this.f357120f;
                pVar = (di5.p) this.f357119e;
                ?? r46 = (kotlinx.coroutines.sync.d) this.f357118d;
                x0Var = (x0) this.f357122h;
                ResultKt.throwOnFailure(obj);
                kVar = r46;
            }
            this.f357122h = kVar;
            this.f357118d = null;
            this.f357119e = null;
            this.f357120f = jCurrentTimeMillis;
            this.f357121g = 2;
            Object objInvoke = pVar.invoke(x0Var, this);
            if (objInvoke == aVar) {
                return aVar;
            }
            dVar = kVar;
            obj = objInvoke;
            j16 = jCurrentTimeMillis;
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            String str3 = m.f357159q;
            StringBuilder sb62 = new StringBuilder("cameraAsyncWithSync End[");
            String str22 = this.f357124m;
            sb62.append(str22);
            sb62.append("] total cost:");
            long j172 = this.f357125n;
            sb62.append(jCurrentTimeMillis22 - j172);
            sb62.append(" post cost:");
            sb62.append(j16 - j172);
            sb62.append(" exec cost:");
            sb62.append(jCurrentTimeMillis22 - j16);
            m2.j("MicroMsg.Camera.Coroutines", sb62.toString(), null);
            mVar.o(str22, jCurrentTimeMillis22 - j172);
            return obj;
        } catch (Throwable th8) {
            dVar = kVar;
            th6 = th8;
            ((kotlinx.coroutines.sync.k) dVar).d(null);
            throw th6;
        }
    }
}
