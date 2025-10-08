package xl3;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.p1;
import oh5.f0;
import y64.v;

/* loaded from: classes9.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f424726d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f424727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f424728f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f424728f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f424728f, continuation);
        mVar.f424727e = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((f) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424726d;
        o oVar = this.f424728f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar2 = (f) this.f424727e;
            m2.j("MicroMsg.RingtonePlayerFlow", "actionFlow collect, state:" + fVar2.f424712c, null);
            if (fVar2.f424712c == 3) {
                ((g3) oVar.f424732e).i(new e(0L, 1));
                oVar.E3();
            } else {
                long j16 = fVar2.f424710a;
                cm3.i iVar = fVar2.f424711b;
                if (iVar == null) {
                    ((g3) oVar.f424732e).i(new e(j16, 1));
                    oVar.E3();
                } else {
                    ((g3) oVar.f424732e).i(new e(j16, 1));
                    oVar.E3();
                    this.f424727e = fVar2;
                    this.f424726d = 1;
                    oVar.getClass();
                    Object objG = kotlinx.coroutines.l.g(p1.f293216c, new h(oVar, iVar, null), this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    fVar = fVar2;
                    obj = objG;
                }
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fVar = (f) this.f424727e;
        ResultKt.throwOnFailure(obj);
        cm3.i iVar2 = (cm3.i) obj;
        if (iVar2 != null) {
            long j17 = fVar.f424710a;
            v vVar = oVar.f424737m;
            if (vVar == null) {
                oVar.f424736i = j17;
                oVar.B3(iVar2);
            } else if (j17 != oVar.f424736i) {
                oVar.E3();
                oVar.f424736i = j17;
                oVar.B3(iVar2);
            } else {
                if (vVar.s()) {
                    oVar.E3();
                } else {
                    oVar.E3();
                    oVar.f424736i = j17;
                    oVar.B3(iVar2);
                }
            }
        }
        return f0.f319900a;
    }
}
