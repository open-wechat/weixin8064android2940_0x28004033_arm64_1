package a10;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;
import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import dz0.o9;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f400d;

    /* renamed from: e, reason: collision with root package name */
    public int f401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f404h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f405i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f406m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f407n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ v f408o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(long j16, long j17, String str, byte[] bArr, boolean z16, long j18, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f402f = j16;
        this.f403g = j17;
        this.f404h = str;
        this.f405i = bArr;
        this.f406m = z16;
        this.f407n = j18;
        this.f408o = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f402f, this.f403g, this.f404h, this.f405i, this.f406m, this.f407n, this.f408o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        Object objP;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f401e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        v vVar = this.f408o;
        long j17 = this.f402f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.FlutterEngineService", "sendAsync: start " + j17, null);
                long j18 = this.f403g;
                String str = this.f404h;
                kotlin.jvm.internal.o.d(str);
                byte[] bArr = this.f405i;
                kotlin.jvm.internal.o.d(bArr);
                o9 o9Var = new o9(new FlutterCgiRequest(j18, str, bArr, this.f406m, this.f407n));
                j16 = jCurrentTimeMillis;
                this.f400d = j16;
                this.f401e = 1;
                objP = o9Var.p(this);
                if (objP == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j19 = this.f400d;
                ResultKt.throwOnFailure(obj);
                j16 = j19;
                objP = obj;
            }
            FlutterCgiResponse flutterCgiResponse = (FlutterCgiResponse) objP;
            m2.j("MicroMsg.FlutterEngineService", "sendAsync: end " + j17 + ", cost:" + (System.currentTimeMillis() - j16), null);
            com.tencent.wechat.aff.mm_foundation.a aVar2 = vVar.f411b;
            if (aVar2 != null) {
                aVar2.E(this.f402f, flutterCgiResponse.getErrorType(), flutterCgiResponse.getErrorCode(), flutterCgiResponse.getData());
            }
            return f0Var;
        } catch (Exception unused) {
            com.tencent.wechat.aff.mm_foundation.a aVar3 = vVar.f411b;
            if (aVar3 != null) {
                aVar3.E(this.f402f, 3L, -1L, null);
            }
            return f0Var;
        }
    }
}
