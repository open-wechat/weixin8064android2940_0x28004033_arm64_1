package ro2;

import com.tencent.mm.plugin.finder.view.whatnews.FinderWhatsNewView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderWhatsNewView f347638d;

    public f(FinderWhatsNewView finderWhatsNewView) {
        this.f347638d = finderWhatsNewView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = b.f347633a;
        j1.u().d().x(y2.USERINFO_FINDER_WHATS_NEW_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        g0.INSTANCE.B(1305L, 0L, 1L);
        FinderWhatsNewView finderWhatsNewView = this.f347638d;
        if (finderWhatsNewView.withEnterAnim) {
            finderWhatsNewView.setTranslationX(finderWhatsNewView.getHeight());
            finderWhatsNewView.animate().translationY(0.0f).setDuration(200L).setListener(new g(finderWhatsNewView)).start();
        }
    }
}
