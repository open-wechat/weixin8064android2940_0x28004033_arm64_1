package np0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.AudioWaveformProvider;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.nio.FloatBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MJTime f313065d;

    /* renamed from: e */
    public final /* synthetic */ b3 f313066e;

    /* renamed from: f */
    public final /* synthetic */ ClipSegment f313067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(MJTime mJTime, b3 b3Var, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f313065d = mJTime;
        this.f313066e = b3Var;
        this.f313067f = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(this.f313065d, this.f313066e, this.f313067f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        FloatBuffer floatBuffer;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b3 b3Var = this.f313066e;
        MJTime mJTime = b3Var.f313077a;
        MJTime mJTime2 = this.f313065d;
        MJTimeRange mJTimeRange = mJTime2.bigThan(mJTime) ? new MJTimeRange(MJTime.ZeroTime, b3Var.f313077a) : new MJTimeRange(MJTime.ZeroTime, mJTime2);
        oq0.o.c(mJTimeRange);
        ClipSegment clipSegment = this.f313067f;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioWaveformProvider audioWaveformProvider = new AudioWaveformProvider(clipSegment);
            audioWaveformProvider.c(50.0f, 0);
            com.tencent.maas.moviecomposing.a aVarA = audioWaveformProvider.a(mJTimeRange, 0);
            if (aVarA != null && (floatBuffer = aVarA.f29900a) != null) {
                new Integer(floatBuffer.capacity());
            }
            audioWaveformProvider.b();
            objM311constructorimpl = Result.m311constructorimpl(aVarA);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        com.tencent.maas.moviecomposing.a aVar2 = (com.tencent.maas.moviecomposing.a) objM311constructorimpl;
        if (aVar2 == null) {
            return new float[0];
        }
        FloatBuffer floatBufferA = b3Var.f313078b.a(aVar2.f29900a);
        if (floatBufferA == null) {
            return new float[0];
        }
        int iCapacity = floatBufferA.capacity();
        float[] fArr = new float[iCapacity];
        floatBufferA.get(fArr);
        return ph5.v.q(fArr, 1, iCapacity);
    }
}
