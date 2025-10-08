package po0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f329178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(di5.a aVar) {
        super(0);
        this.f329178d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.MovieComposingMusicPlayer", "firstAudioFrameRendered", null);
        di5.a aVar = this.f329178d;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
