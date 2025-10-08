package oa3;

import com.tencent.mm.plugin.music.ui.view.MarqueeLyricView;

/* loaded from: classes12.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MarqueeLyricView f317513d;

    public a(MarqueeLyricView marqueeLyricView) {
        this.f317513d = marqueeLyricView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarqueeLyricView marqueeLyricView = this.f317513d;
        marqueeLyricView.f141996t.setDuration(marqueeLyricView.f141993q);
        marqueeLyricView.startAnimation(marqueeLyricView.f141996t);
        long j16 = marqueeLyricView.f141993q;
    }
}
