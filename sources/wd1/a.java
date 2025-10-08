package wd1;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class a extends FrameLayout {
    public a(Context context, View view) {
        super(context);
        addView(view);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if ((getParent() instanceof View) && ((View) getParent()).getMeasuredHeight() > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(((View) getParent()).getMeasuredHeight() - is4.a.b(getContext(), com.tencent.mm.sdk.platformtools.d2.j(getContext()) ? e41.t.CTRL_INDEX : 24), Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }
}
