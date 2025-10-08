package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425030d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View guideLayout = this.f425030d.getGuideLayout();
        if (guideLayout != null) {
            return (PAGView) guideLayout.findViewById(R.id.r8l);
        }
        return null;
    }
}
