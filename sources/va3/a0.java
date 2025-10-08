package va3;

import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f380613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(WeakReference weakReference) {
        super(1);
        this.f380613d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g0 g0Var;
        TingMusicLyricsView tingMusicLyricsView;
        String str = (String) obj;
        if (str != null && (g0Var = (g0) this.f380613d.get()) != null && (tingMusicLyricsView = g0Var.f380632o) != null) {
            tingMusicLyricsView.setupLyricContent(str);
        }
        return oh5.f0.f319900a;
    }
}
