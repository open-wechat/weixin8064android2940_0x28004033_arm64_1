package l52;

import android.content.Context;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar) {
        super(0);
        this.f295907d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderMegaVideoMiniView finderMegaVideoMiniView = new FinderMegaVideoMiniView(context);
        qi0.p pVar = new qi0.p(is4.a.b(a3.f181960a, 8));
        finderMegaVideoMiniView.setClipToOutline(true);
        finderMegaVideoMiniView.setOutlineProvider(pVar);
        q qVar = this.f295907d;
        finderMegaVideoMiniView.setOnVideoCompletion(new e(qVar));
        finderMegaVideoMiniView.setOnPlayProgressUpdated(new f(qVar));
        finderMegaVideoMiniView.setOnVideoPause(new g(qVar));
        finderMegaVideoMiniView.setOnVideoPlay(new h(qVar));
        return finderMegaVideoMiniView;
    }
}
