package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424846d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f424846d.getSeekLayout().findViewById(R.id.mhl);
    }
}
