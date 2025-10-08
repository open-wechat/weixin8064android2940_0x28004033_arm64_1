package xm2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class z7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425326d;

    public z7(FinderVideoLayout finderVideoLayout) {
        this.f425326d = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        FinderVideoLayout finderVideoLayout = this.f425326d;
        ViewGroup.LayoutParams layoutParams = finderVideoLayout.getLoading().getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            if (finderVideoLayout.f122934i) {
                int dimension = (int) finderVideoLayout.getLoading().getContext().getResources().getDimension(R.dimen.f36526d7);
                layoutParams.width = dimension;
                layoutParams.height = dimension;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = 0;
                layoutParams2.setMarginEnd(0);
                i16 = 17;
            } else {
                int dimension2 = (int) finderVideoLayout.getLoading().getContext().getResources().getDimension(R.dimen.f36518cz);
                layoutParams.width = dimension2;
                layoutParams.height = dimension2;
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams3.topMargin = dimension2;
                layoutParams3.setMarginEnd(dimension2);
                i16 = 8388661;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
            if (i16 != layoutParams4.gravity) {
                layoutParams4.gravity = i16;
                finderVideoLayout.getLoading().requestLayout();
            }
        }
        finderVideoLayout.X(new k8(finderVideoLayout));
    }
}
