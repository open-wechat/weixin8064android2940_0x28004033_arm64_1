package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.kinda.gen.KOnePxLineView;

/* loaded from: classes10.dex */
public class MMKOnePxLineView extends MMKView<LinearLayout> implements KOnePxLineView {
    private static final String TAG = "MMKOnePxLineView";
    private View mOnePxView;
    private float mOnePxViewHeight;
    private float mOnePxViewWidth;

    private void updateOrientation() {
        this.mOnePxView.setLayoutParams(this.mOnePxViewWidth >= this.mOnePxViewHeight ? new LinearLayout.LayoutParams(-1, 1) : new LinearLayout.LayoutParams(1, -1));
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView, com.tencent.kinda.gen.KView
    public void setHeight(float f16) {
        super.setHeight(f16);
        this.mOnePxViewHeight = f16;
        updateOrientation();
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView, com.tencent.kinda.gen.KView
    public void setWidth(float f16) {
        super.setWidth(f16);
        this.mOnePxViewWidth = f16;
        updateOrientation();
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public LinearLayout createView(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.mOnePxView = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        this.mOnePxViewWidth = -1.0f;
        this.mOnePxViewHeight = 1.0f;
        linearLayout.addView(this.mOnePxView, layoutParams);
        return linearLayout;
    }
}
