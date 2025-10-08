package ii3;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.utils.MJVideoClassifier;
import com.tencent.mm.sdk.platformtools.m2;
import js0.q7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l2;

/* loaded from: classes6.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f270388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f270389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f270389e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f270389e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJError.MaasEC maasEC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f270388d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.n0 n0Var = (zj0.n0) bv4.n0.c(zj0.n0.class);
            this.f270388d = 1;
            ((q7) n0Var).getClass();
            obj = l2.f299782a.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            m2.e("MicroMsg.AudioMaasClassifier", "load maas so error", null);
            return f0Var;
        }
        q qVar = this.f270389e;
        if (qVar.f270398a == null) {
            MJVideoClassifier mJVideoClassifier = new MJVideoClassifier();
            qVar.f270398a = mJVideoClassifier;
            MJError mJErrorD = mJVideoClassifier.d(qVar.c());
            StringBuilder sb6 = new StringBuilder("init result >> ");
            sb6.append(Thread.currentThread().getName());
            sb6.append(", ");
            MJVideoClassifier mJVideoClassifier2 = qVar.f270398a;
            sb6.append(mJVideoClassifier2 != null ? mJVideoClassifier2.hashCode() : 0);
            sb6.append(", ");
            sb6.append((mJErrorD == null || (maasEC = mJErrorD.f29625ec) == null) ? null : new Integer(maasEC.getErrorCode()));
            sb6.append(", ");
            sb6.append(mJErrorD != null ? mJErrorD.message : null);
            m2.j("MicroMsg.AudioMaasClassifier", sb6.toString(), null);
        }
        return f0Var;
    }
}
