package el1;

import android.widget.TextView;
import com.tencent.mm.plugin.brandservice.ui.widget.MPCollapseTextLayout;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MPCollapseTextLayout f221984d;

    public f(MPCollapseTextLayout mPCollapseTextLayout) {
        this.f221984d = mPCollapseTextLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MPCollapseTextLayout mPCollapseTextLayout = this.f221984d;
        TextView textView = mPCollapseTextLayout.f89221m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = mPCollapseTextLayout.f89221m;
        if (textView2 == null) {
            return;
        }
        textView2.setText(mPCollapseTextLayout.f89215d);
    }
}
