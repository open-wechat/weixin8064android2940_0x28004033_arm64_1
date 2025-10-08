package xm2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425052d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View guideLayout = this.f425052d.getGuideLayout();
        if (guideLayout != null) {
            return (TextView) guideLayout.findViewById(R.id.r8m);
        }
        return null;
    }
}
