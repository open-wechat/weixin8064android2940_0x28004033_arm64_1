package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;

/* loaded from: classes3.dex */
public final class vl implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xl f431994d;

    public vl(xl xlVar) {
        this.f431994d = xlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xl xlVar = this.f431994d;
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopViewQ3 = xlVar.Q3();
        boolean zIsShown = finderLiveInfiniteLoopViewQ3 != null ? finderLiveInfiniteLoopViewQ3.isShown() : false;
        View viewF3 = xlVar.F3(R.id.egj);
        if (viewF3 != null) {
            ViewGroup.LayoutParams layoutParams = viewF3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = zIsShown ? xlVar.B3().getResources().getDimensionPixelOffset(R.dimen.d7) : -2;
            }
            viewF3.requestLayout();
        }
    }
}
