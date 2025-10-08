package gb3;

import android.content.Context;
import com.tencent.mm.plugin.mv.ui.open.text_status.TingMusicLyricsView;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f237146d;

    /* renamed from: e */
    public final /* synthetic */ TingMusicLyricsView f237147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, TingMusicLyricsView tingMusicLyricsView) {
        super(0);
        this.f237146d = context;
        this.f237147e = tingMusicLyricsView;
    }

    @Override // di5.a
    public Object invoke() {
        return new i(this.f237146d, this.f237147e);
    }
}
