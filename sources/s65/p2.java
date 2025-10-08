package s65;

import android.widget.LinearLayout;
import com.tencent.mm.view.MediaBanner;

/* loaded from: classes9.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MediaBanner f352581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(MediaBanner mediaBanner) {
        super(0);
        this.f352581d = mediaBanner;
    }

    @Override // di5.a
    public Object invoke() {
        MediaBanner mediaBanner = this.f352581d;
        if (mediaBanner.getStyle() == o2.f352573d) {
            return new LinearLayout(mediaBanner.getContext());
        }
        return null;
    }
}
