package va3;

import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f380653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f380654e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, long j16) {
        super(0);
        this.f380653d = pVar;
        this.f380654e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        TingMusicLyricsView tingMusicLyricsView = this.f380653d.f380667i;
        if (tingMusicLyricsView != null) {
            tingMusicLyricsView.setupCurrentTime((int) this.f380654e);
        }
        return oh5.f0.f319900a;
    }
}
