package v54;

import ch0.h;
import ch0.j;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import e64.f1;
import e64.g1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f378865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f378866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f378867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f378868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j16, long j17, long j18, Continuation continuation) {
        super(2, continuation);
        this.f378866e = j16;
        this.f378867f = j17;
        this.f378868g = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f378866e, this.f378867f, this.f378868g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f378865d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb6 = new StringBuilder("getTextStatusHistoryList >> ");
                long j16 = this.f378866e;
                sb6.append(j16);
                sb6.append(", ");
                long j17 = this.f378867f;
                sb6.append(j17);
                sb6.append(", ");
                long j18 = this.f378868g;
                sb6.append(j18);
                m2.j("MicroMsg.TextStatusHistoryCgiHelper", sb6.toString(), null);
                i iVar = new i();
                f1 f1Var = new f1();
                f1Var.f219083e = j16;
                f1Var.f219084f = j17;
                f1Var.f219085g = j18;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = f1Var;
                lVar.f66575b = new g1();
                lVar.f66577d = 4245;
                lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetselfhistories";
                iVar.k(lVar.a());
                this.f378865d = 1;
                obj = h.b(iVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            g1 g1Var = (g1) ((f) obj).f66523d;
            if (g1Var != null) {
                return g1Var.f219102d;
            }
            return null;
        } catch (j e16) {
            m2.e("MicroMsg.TextStatusHistoryCgiHelper", "getTextStatusHistoryList error >> " + e16, null);
            return null;
        }
    }
}
