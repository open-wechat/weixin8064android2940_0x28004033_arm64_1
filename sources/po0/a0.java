package po0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f329113d;

    /* renamed from: e */
    public final /* synthetic */ AudioCacheInfo f329114e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f329115f;

    /* renamed from: g */
    public final /* synthetic */ c0 f329116g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f329117h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AudioCacheInfo audioCacheInfo, di5.p pVar, c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f329114e = audioCacheInfo;
        this.f329115f = pVar;
        this.f329116g = c0Var;
        this.f329117h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f329114e, this.f329115f, this.f329116g, this.f329117h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c0 c0Var = this.f329116g;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329113d;
        AudioCacheInfo audioCacheInfo = this.f329114e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.MovieComposingMusicPlayer", "play music: " + audioCacheInfo, null);
                di5.p pVar = this.f329115f;
                if (pVar != null) {
                    this.f329113d = 1;
                    if (pVar.invoke(audioCacheInfo, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            c0.b(c0Var, audioCacheInfo, this.f329117h);
            b bVar = c0Var.f329122b;
            if (bVar != null) {
                bVar.O();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MovieComposingMusicPlayer", "play music " + audioCacheInfo + " fail:" + e16.getLocalizedMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
