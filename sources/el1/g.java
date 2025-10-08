package el1;

import com.tencent.mm.plugin.brandservice.ui.widget.MPCollapseTextLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MPCollapseTextLayout f221985d;

    public g(MPCollapseTextLayout mPCollapseTextLayout) {
        this.f221985d = mPCollapseTextLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMNeat7extView mMNeat7extView = this.f221985d.f89220i;
        if (mMNeat7extView != null) {
            mMNeat7extView.requestLayout();
        }
    }
}
