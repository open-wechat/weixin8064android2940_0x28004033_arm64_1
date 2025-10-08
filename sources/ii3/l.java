package ii3;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.utils.MJAudioPCMExtractor;
import com.tencent.maas.utils.MJVideoClassifier;
import com.tencent.maas.utils.MJVideoClassifierResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f270376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f270377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f270378f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f270377e = qVar;
        this.f270378f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f270377e, this.f270378f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ByteBuffer byteBufferA;
        oh5.f0 f0Var;
        MJError.MaasEC maasEC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f270376d;
        q qVar = this.f270377e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.AudioMaasClassifier", "classifierResult " + Thread.currentThread().getName(), null);
            this.f270376d = 1;
            obj = qVar.f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            m2.e("MicroMsg.AudioMaasClassifier", "classifierResult but is init error", null);
            return null;
        }
        q2 q2Var = qVar.f270402e;
        if ((q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) || qVar.f270398a == null) {
            m2.e("MicroMsg.AudioMaasClassifier", "classifierResult but is release", null);
            return null;
        }
        String str = this.f270378f;
        String strI = w6.i(str, true);
        m2.j("MicroMsg.AudioMaasClassifier", "classifierResult >> " + str + ", " + strI, null);
        if (strI != null) {
            try {
                byteBufferA = MJAudioPCMExtractor.a(new File(strI), 2, 1, 16000, MJTimeRange.fromSecondsStartTimeDuration(0.0d, 3.0d));
            } catch (IllegalArgumentException e16) {
                m2.e("MicroMsg.AudioMaasClassifier", "get pcm data is error " + e16.getMessage(), null);
                byteBufferA = null;
            }
            m2.j("MicroMsg.AudioMaasClassifier", "get audioBuffer finish", null);
            if (byteBufferA != null) {
                MJVideoClassifier mJVideoClassifier = qVar.f270398a;
                MJError mJErrorB = mJVideoClassifier != null ? mJVideoClassifier.b(byteBufferA) : null;
                StringBuilder sb6 = new StringBuilder("feed audio frame >> ");
                sb6.append((mJErrorB == null || (maasEC = mJErrorB.f29625ec) == null) ? null : new Integer(maasEC.getErrorCode()));
                m2.j("MicroMsg.AudioMaasClassifier", sb6.toString(), null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.AudioMaasClassifier", "get pcm data is null", null);
            }
        }
        m2.j("MicroMsg.AudioMaasClassifier", "start calculateClassifyResult", null);
        MJVideoClassifier mJVideoClassifier2 = qVar.f270398a;
        MJVideoClassifierResult mJVideoClassifierResultA = mJVideoClassifier2 != null ? mJVideoClassifier2.a() : null;
        if (mJVideoClassifierResultA != null) {
            m2.j("MicroMsg.AudioMaasClassifier", "get data success", null);
            return q.f270396g.a(mJVideoClassifierResultA, qVar.d());
        }
        m2.j("MicroMsg.AudioMaasClassifier", "get result error", null);
        return null;
    }
}
