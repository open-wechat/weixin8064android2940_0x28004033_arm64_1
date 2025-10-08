package mr4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f306435d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f306436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f306437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f306438g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f306437f = j16;
        this.f306438g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f306437f, this.f306438g, continuation);
        kVar.f306436e = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306435d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f306436e;
            long j16 = this.f306437f;
            this.f306436e = x0Var;
            this.f306435d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        o oVar = o.f306446a;
        Map mapC = oVar.c();
        l lVar = this.f306438g;
        synchronized (mapC) {
            kr4.h hVar = (kr4.h) oVar.c().get(new Integer(lVar.f306441c));
            if (hVar != null) {
                m2.j("MicroMsg.PageLifecycleLogic", "check end cur back 4tab cnt = " + hVar.f293805c, null);
                int i17 = hVar.f293805c - 1;
                hVar.f293805c = i17;
                if (i17 >= 0) {
                    m2.j("MicroMsg.PageLifecycleLogic", "red dot is consumed!", null);
                    lVar.a(true);
                } else {
                    oVar.c().remove(new Integer(lVar.f306441c));
                    m2.j("MicroMsg.PageLifecycleLogic", "red dot is not consumed", null);
                    lVar.a(false);
                }
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.PageLifecycleLogic", "get page delay info err", null);
            }
        }
        return f0.f319900a;
    }
}
