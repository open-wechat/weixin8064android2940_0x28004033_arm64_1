package xm2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424917d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f424917d;
        Object parent = finderFullSeekBarLayout.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ViewGroup viewGroup = (ViewGroup) ((View) parent).findViewById(R.id.g1y);
        if (!finderFullSeekBarLayout.f122777s) {
            viewGroup.setOnTouchListener(finderFullSeekBarLayout.D1);
        }
        return viewGroup;
    }
}
