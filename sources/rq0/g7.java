package rq0;

import com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.VideoClipWrapper;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f347968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cp0.t6 f347969f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f347970g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(ClipSegment clipSegment, cp0.t6 t6Var, y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f347968e = clipSegment;
        this.f347969f = t6Var;
        this.f347970g = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g7(this.f347968e, this.f347969f, this.f347970g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ComposingDefines$ClipSkimOptions composingDefines$ClipSkimOptions;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347967d;
        final boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cp0.t6 t6Var = this.f347969f;
            kotlin.jvm.internal.o.g(t6Var, "<this>");
            int iOrdinal = t6Var.ordinal();
            if (iOrdinal != 0) {
                final boolean z17 = false;
                if (iOrdinal == 1) {
                    composingDefines$ClipSkimOptions = new Object(z17, z17) { // from class: com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions

                        /* renamed from: a, reason: collision with root package name */
                        public final int f29817a;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f29817a = z17 ? (z17 ? 1 : 0) | 2 : z17;
                        }

                        public boolean useAssetAspectRatio() {
                            return (this.f29817a & 1) != 0;
                        }

                        public boolean useTimelineVideoSettings() {
                            return (this.f29817a & 2) != 0;
                        }
                    };
                } else if (iOrdinal == 2) {
                    composingDefines$ClipSkimOptions = new Object(z16, z17) { // from class: com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions

                        /* renamed from: a, reason: collision with root package name */
                        public final int f29817a;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f29817a = z17 ? (z16 ? 1 : 0) | 2 : z16;
                        }

                        public boolean useAssetAspectRatio() {
                            return (this.f29817a & 1) != 0;
                        }

                        public boolean useTimelineVideoSettings() {
                            return (this.f29817a & 2) != 0;
                        }
                    };
                } else {
                    if (iOrdinal != 3) {
                        throw new oh5.j();
                    }
                    composingDefines$ClipSkimOptions = new Object(z17, z16) { // from class: com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions

                        /* renamed from: a, reason: collision with root package name */
                        public final int f29817a;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f29817a = z16 ? (z17 ? 1 : 0) | 2 : z17;
                        }

                        public boolean useAssetAspectRatio() {
                            return (this.f29817a & 1) != 0;
                        }

                        public boolean useTimelineVideoSettings() {
                            return (this.f29817a & 2) != 0;
                        }
                    };
                }
            } else {
                composingDefines$ClipSkimOptions = new Object(z16, z16) { // from class: com.tencent.maas.moviecomposing.ComposingDefines$ClipSkimOptions

                    /* renamed from: a, reason: collision with root package name */
                    public final int f29817a;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.f29817a = z16 ? (z16 ? 1 : 0) | 2 : z16;
                    }

                    public boolean useAssetAspectRatio() {
                        return (this.f29817a & 1) != 0;
                    }

                    public boolean useTimelineVideoSettings() {
                        return (this.f29817a & 2) != 0;
                    }
                };
            }
            ClipSegment clipSegment = this.f347968e;
            clipSegment.getClass();
            Timeline timelineD = clipSegment.D();
            VideoClipWrapper videoClipWrapperX0 = timelineD != null ? ClipSegment.X0(clipSegment, composingDefines$ClipSkimOptions, timelineD) : null;
            if (videoClipWrapperX0 == null) {
                return Boolean.FALSE;
            }
            y8 y8Var = this.f347970g;
            th5.l lVar = y8Var.f348522x;
            f7 f7Var = new f7(y8Var, videoClipWrapperX0, clipSegment, null);
            this.f347967d = 1;
            obj = kotlinx.coroutines.l.g(lVar, f7Var, this);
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
