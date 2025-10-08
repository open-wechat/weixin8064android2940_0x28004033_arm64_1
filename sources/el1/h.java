package el1;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.widget.MPCollapseTextLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes12.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MPCollapseTextLayout f221986d;

    public h(MPCollapseTextLayout mPCollapseTextLayout) {
        this.f221986d = mPCollapseTextLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewParent parent;
        MPCollapseTextLayout mPCollapseTextLayout = this.f221986d;
        TextView textView = mPCollapseTextLayout.f89221m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = mPCollapseTextLayout.f89221m;
        if (textView2 != null) {
            textView2.setMaxLines(mPCollapseTextLayout.f89218g);
        }
        TextView textView3 = mPCollapseTextLayout.f89221m;
        if (textView3 != null) {
            textView3.setText(mPCollapseTextLayout.f89215d);
        }
        TextView textView4 = mPCollapseTextLayout.f89222n;
        if (textView4 != null) {
            textView4.setPadding(0, 0, 0, 0);
        }
        MMNeat7extView mMNeat7extView = mPCollapseTextLayout.f89220i;
        if (mMNeat7extView != null) {
            mMNeat7extView.setVisibility(8);
        }
        TextView textView5 = mPCollapseTextLayout.f89222n;
        ViewGroup.LayoutParams layoutParams = textView5 != null ? textView5.getLayoutParams() : null;
        if (layoutParams != null && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(12);
            layoutParams2.removeRule(3);
            layoutParams2.addRule(3, R.id.ci3);
        }
        TextView textView6 = mPCollapseTextLayout.f89222n;
        if (textView6 == null || (parent = textView6.getParent()) == null) {
            return;
        }
        parent.requestLayout();
    }
}
