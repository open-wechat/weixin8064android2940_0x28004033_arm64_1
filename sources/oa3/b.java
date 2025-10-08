package oa3;

import com.tencent.mm.plugin.music.ui.view.MarqueeLyricView;

/* loaded from: classes12.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MarqueeLyricView f317514d;

    public b(MarqueeLyricView marqueeLyricView) {
        this.f317514d = marqueeLyricView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarqueeLyricView marqueeLyricView = this.f317514d;
        int i16 = marqueeLyricView.f141989m;
        int i17 = marqueeLyricView.f141990n;
        int i18 = marqueeLyricView.f141991o;
        marqueeLyricView.f141986g.startScroll(marqueeLyricView.f141989m, 0, marqueeLyricView.f141990n, 0, marqueeLyricView.f141991o);
        marqueeLyricView.invalidate();
    }
}
