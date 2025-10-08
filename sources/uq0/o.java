package uq0;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;

/* loaded from: classes12.dex */
public class o {

    /* renamed from: a */
    public final RelativeLayout f374772a;

    /* renamed from: b */
    public final TextView f374773b;

    public o(MJSlidingTabLayout mJSlidingTabLayout) {
        RelativeLayout relativeLayout = new RelativeLayout(mJSlidingTabLayout.getContext());
        this.f374772a = relativeLayout;
        TextView textView = new TextView(mJSlidingTabLayout.getContext());
        this.f374773b = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.setClipChildren(true);
        relativeLayout.setClipToPadding(false);
        relativeLayout.addView(textView, layoutParams);
    }
}
