package va3;

import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f380620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f380621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var, long j16) {
        super(0);
        this.f380620d = g0Var;
        this.f380621e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        TingMusicLyricsView tingMusicLyricsView = this.f380620d.f380632o;
        if (tingMusicLyricsView != null) {
            tingMusicLyricsView.setupCurrentTime((int) this.f380621e);
        }
        return oh5.f0.f319900a;
    }
}
