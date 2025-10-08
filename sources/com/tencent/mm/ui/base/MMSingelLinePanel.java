package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import hh0.a;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class MMSingelLinePanel extends MMTagPanel {
    public final LinkedList M;
    public int N;
    public int P;
    public boolean Q;
    public TextView R;
    public int S;
    public int T;
    public Boolean U;

    public MMSingelLinePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.U.booleanValue()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void e() {
        super.e();
        TextView textView = new TextView(getContext());
        this.R = textView;
        textView.setText("...");
        this.R.setTextColor(getResources().getColor(R.color.aaq));
        this.R.setLayoutParams(generateDefaultLayoutParams());
        addView(this.R);
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.U.booleanValue()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.FlowLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        boolean z17 = this.Q;
        int i26 = 8;
        LinkedList linkedList = this.M;
        if (!z17) {
            int childCount = getChildCount();
            int i27 = i18 - i16;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingLeft2 = paddingLeft;
            int i28 = 0;
            for (int i29 = 0; i29 < childCount; i29++) {
                View childAt = getChildAt(i29);
                if (childAt.getVisibility() != 8 && childAt != this.R) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (paddingLeft2 + measuredWidth + getPaddingRight() > i27) {
                        paddingLeft2 = getPaddingLeft();
                        paddingTop += ((Integer) linkedList.get(i28)).intValue() + this.P;
                        i28++;
                    }
                    int iIntValue = ((((Integer) linkedList.get(i28)).intValue() - measuredHeight) / 2) + paddingTop;
                    childAt.layout(paddingLeft2, iIntValue, paddingLeft2 + measuredWidth, measuredHeight + iIntValue);
                    paddingLeft2 += measuredWidth + this.N;
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        int i36 = (i18 - i16) - this.S;
        int paddingLeft3 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i46 = 0;
        while (i37 < childCount2) {
            View childAt2 = getChildAt(i37);
            if (childAt2.getVisibility() != i26 && childAt2 != this.R) {
                int measuredWidth2 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight();
                if (paddingLeft3 + measuredWidth2 + getPaddingRight() > i36) {
                    paddingLeft3 = getPaddingLeft();
                    paddingTop2 += ((Integer) linkedList.get(i38)).intValue() + this.P;
                    i38++;
                }
                if (i38 < 1) {
                    int i47 = paddingTop2 + 0;
                    childAt2.layout(paddingLeft3, i47, paddingLeft3 + measuredWidth2, measuredHeight2 + i47);
                    i39 = paddingLeft3 + measuredWidth2 + this.N;
                    i46 = paddingTop2;
                    paddingLeft3 = i39;
                }
            }
            i37++;
            i26 = 8;
        }
        TextView textView = this.R;
        if (textView != null) {
            if (i38 > 0) {
                textView.layout(i39, i46, this.S + i39, this.T + i46);
            } else {
                textView.layout(0, 0, 0, 0);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.FlowLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        TextView textView;
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i17) - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        LinkedList linkedList = this.M;
        linkedList.clear();
        int iMakeMeasureSpec = View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
        if (this.Q && (textView = this.R) != null) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
            this.S = this.R.getMeasuredWidth();
            this.T = this.R.getMeasuredHeight();
        }
        if (this.Q) {
            size -= this.S;
        }
        int iMax = 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (i19 + measuredWidth > size) {
                    i26 += this.P + iMax;
                    linkedList.add(Integer.valueOf(iMax));
                    iMax = 0;
                    i19 = 0;
                }
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                i19 += measuredWidth + this.N;
                i18 = measuredHeight;
            }
        }
        linkedList.add(Integer.valueOf(iMax));
        if (this.Q || View.MeasureSpec.getMode(i17) == 0) {
            getPaddingTop();
            getPaddingBottom();
        } else if (View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE && i26 + iMax < size2) {
            getPaddingTop();
            getPaddingBottom();
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i16), i18);
    }

    public void setSingleLine(boolean z16) {
        this.Q = z16;
        TextView textView = new TextView(getContext());
        this.R = textView;
        textView.setText("...");
        this.R.setLayoutParams(generateDefaultLayoutParams());
        addView(this.R);
    }

    public MMSingelLinePanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = new LinkedList();
        this.N = 0;
        this.P = 0;
        this.Q = true;
        this.S = 0;
        this.T = 0;
        this.U = Boolean.FALSE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261578h);
        try {
            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
