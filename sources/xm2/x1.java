package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderInterceptHorizontalLinearLayout;

/* loaded from: classes2.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425267d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425267d;
        Object parent = finderFullSeekBarLayout.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        FinderInterceptHorizontalLinearLayout finderInterceptHorizontalLinearLayout = (FinderInterceptHorizontalLinearLayout) ((View) parent).findViewById(R.id.qma);
        if (finderInterceptHorizontalLinearLayout == null) {
            return null;
        }
        if (!finderFullSeekBarLayout.f122777s) {
            return finderInterceptHorizontalLinearLayout;
        }
        finderInterceptHorizontalLinearLayout.setOnTouchListener(finderFullSeekBarLayout.D1);
        return finderInterceptHorizontalLinearLayout;
    }
}
