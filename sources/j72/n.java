package j72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jb4;
import wq4.tx1;
import wq4.ws1;
import wq4.zs1;
import zd2.r4;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws1 f278275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f278276f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ws1 ws1Var, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f278275e = ws1Var;
        this.f278276f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f278275e, this.f278276f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278274d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ws1 ws1Var = this.f278275e;
            jb4 jb4Var = ws1Var.f413673f;
            boolean z16 = jb4Var != null && jb4Var.f402246g == 1;
            q qVar = this.f278276f;
            if (z16) {
                r4 r4Var = (r4) qVar.f278306e.business(r4.class);
                String str = ws1Var.f413671d;
                if (str == null) {
                    str = "";
                }
                Object objB3 = r4Var.B3(str);
                Object obj2 = objB3 instanceof zs1 ? (zs1) objB3 : null;
                String str2 = qVar.f278307f;
                StringBuilder sb6 = new StringBuilder("onPageResume cacheCouponInfo:");
                sb6.append(ah0.b0.g(obj2 != null ? obj2 : ""));
                m2.j(str2, sb6.toString(), null);
                this.f278274d = 1;
                if (q.a(qVar, ws1Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (jb4Var != null && jb4Var.f402246g == 0) {
                    r4 r4Var2 = (r4) qVar.f278306e.business(r4.class);
                    String str3 = ws1Var.f413671d;
                    if (str3 == null) {
                        str3 = "";
                    }
                    Object objB32 = r4Var2.B3(str3);
                    com.tencent.mm.protobuf.e eVar = objB32 instanceof tx1 ? (tx1) objB32 : null;
                    String str4 = qVar.f278307f;
                    StringBuilder sb7 = new StringBuilder("onPageResume cacheRedPacketInfo:");
                    sb7.append(ah0.b0.g(eVar != null ? eVar : ""));
                    m2.j(str4, sb7.toString(), null);
                    if (!(eVar != null && eVar.getBoolean(0))) {
                        this.f278274d = 2;
                        if (q.c(qVar, ws1Var, this) == aVar) {
                            return aVar;
                        }
                    }
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
