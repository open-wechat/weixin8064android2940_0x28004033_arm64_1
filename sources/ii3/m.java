package ii3;

import com.tencent.maas.utils.MJVideoClassifier;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f270379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f270380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f270380e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f270380e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f270379d;
        q qVar = this.f270380e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = qVar.f270401d;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            qVar.f270401d = null;
            kotlinx.coroutines.e1 e1Var = qVar.f270403f;
            if (e1Var != null) {
                this.f270379d = 1;
                if (u2.d(e1Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        qVar.f270403f = null;
        if (qVar.f270398a != null) {
            StringBuilder sb6 = new StringBuilder("destroy ");
            sb6.append(Thread.currentThread().getName());
            sb6.append(' ');
            MJVideoClassifier mJVideoClassifier = qVar.f270398a;
            sb6.append(mJVideoClassifier != null ? mJVideoClassifier.hashCode() : 0);
            m2.j("MicroMsg.AudioMaasClassifier", sb6.toString(), null);
            MJVideoClassifier mJVideoClassifier2 = qVar.f270398a;
            if (mJVideoClassifier2 != null && mJVideoClassifier2.e()) {
                m2.j("MicroMsg.AudioMaasClassifier", "release resource", null);
                MJVideoClassifier mJVideoClassifier3 = qVar.f270398a;
                if (mJVideoClassifier3 != null) {
                    mJVideoClassifier3.f();
                }
            }
            qVar.f270398a = null;
        }
        return oh5.f0.f319900a;
    }
}
