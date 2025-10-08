package rq0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.utils.MJAudioPCMExtractor;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f348353d;

    /* renamed from: e */
    public Object f348354e;

    /* renamed from: f */
    public Object f348355f;

    /* renamed from: g */
    public Object f348356g;

    /* renamed from: h */
    public int f348357h;

    /* renamed from: i */
    public final /* synthetic */ ClipSegment f348358i;

    /* renamed from: m */
    public final /* synthetic */ la f348359m;

    /* renamed from: n */
    public final /* synthetic */ String f348360n;

    /* renamed from: o */
    public final /* synthetic */ bo0.b f348361o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(ClipSegment clipSegment, la laVar, String str, bo0.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f348358i = clipSegment;
        this.f348359m = laVar;
        this.f348360n = str;
        this.f348361o = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t9(this.f348358i, this.f348359m, this.f348360n, this.f348361o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348357h;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ClipSegment clipSegment = this.f348358i;
            this.f348353d = clipSegment;
            la laVar = this.f348359m;
            this.f348354e = laVar;
            String str = this.f348360n;
            this.f348355f = str;
            bo0.b bVar = this.f348361o;
            this.f348356g = bVar;
            this.f348357h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(new s9(laVar));
            MJTimeRange mJTimeRangeX1 = clipSegment.x1();
            kotlin.jvm.internal.o.f(mJTimeRangeX1, "getTimeRangeInMedia(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                ByteBuffer byteBufferA = MJAudioPCMExtractor.a(new File(str), 2, 1, 16000, mJTimeRangeX1);
                kotlin.jvm.internal.o.d(byteBufferA);
                boolean zBooleanValue = bVar.d(byteBufferA).booleanValue();
                StringBuilder sb6 = new StringBuilder("asrAudioLocalCheck: localResult ");
                sb6.append(zBooleanValue);
                com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", sb6.toString(), null);
                if (!zBooleanValue) {
                    z16 = false;
                }
                rVar.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", "asrAudioLocalCheck: extractAudioPCM failed, error message = " + thM314exceptionOrNullimpl.getMessage(), null);
                rVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
