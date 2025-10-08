package sn2;

import com.tencent.mm.plugin.finder.view.base.MediaPlayBanner;
import s65.k3;
import s65.o1;

/* loaded from: classes9.dex */
public final class e implements k3 {

    /* renamed from: d */
    public final /* synthetic */ MediaPlayBanner f357627d;

    public e(MediaPlayBanner mediaPlayBanner) {
        this.f357627d = mediaPlayBanner;
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        MediaPlayBanner mediaPlayBanner = this.f357627d;
        mediaPlayBanner.setFocusPosition(i16);
        o1 indicator = mediaPlayBanner.getIndicator();
        if (indicator != null) {
            indicator.setCurrentIndex(i16);
        }
        mediaPlayBanner.getPageChangeCallback();
    }
}
