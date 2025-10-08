package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;

/* loaded from: classes6.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f348032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348033e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(SynthSpecWrapper synthSpecWrapper, y8 y8Var) {
        super(1);
        this.f348032d = synthSpecWrapper;
        this.f348033e = y8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SynthSpecWrapper synthSpecWrapper = this.f348032d;
        if (synthSpecWrapper != null) {
            synthSpecWrapper.a();
        }
        PlaybackSession playbackSession = this.f348033e.G;
        if (playbackSession != null) {
            playbackSession.release();
        }
        return oh5.f0.f319900a;
    }
}
