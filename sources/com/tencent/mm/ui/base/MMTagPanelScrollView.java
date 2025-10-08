package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.LinkedList;
import tw4.d7;

/* loaded from: classes3.dex */
public class MMTagPanelScrollView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public final d7 f185997d;

    /* renamed from: e, reason: collision with root package name */
    public int f185998e;

    /* renamed from: f, reason: collision with root package name */
    public int f185999f;

    public MMTagPanelScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185997d = new d7(null);
        this.f185998e = 0;
        this.f185999f = 2;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        scrollBy(0, i19);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        super.onMeasure(i16, i17);
        if (getChildCount() <= 0) {
            return;
        }
        int i19 = 0;
        if (getChildAt(0) instanceof MMTagPanel) {
            MMTagPanel mMTagPanel = (MMTagPanel) getChildAt(0);
            MMEditText mMEditText = mMTagPanel.F;
            boolean zIsFocused = mMEditText == null ? false : mMEditText.isFocused();
            if (mMTagPanel.getLineCount() == this.f185999f) {
                this.f185998e = mMTagPanel.getMeasuredHeight() + getResources().getDimensionPixelOffset(R.dimen.f36740j8);
            }
            if (mMTagPanel.getLineCount() >= this.f185999f) {
                int size = View.MeasureSpec.getSize(i16);
                int i26 = this.f185999f;
                LinkedList linkedList = mMTagPanel.f185654f;
                int iMax = Math.max(0, Math.min(linkedList.size(), i26));
                int paddingTop = mMTagPanel.getPaddingTop();
                while (true) {
                    i18 = iMax - 1;
                    if (i19 >= i18) {
                        break;
                    }
                    paddingTop += ((Integer) linkedList.get(i19)).intValue() + mMTagPanel.f185653e;
                    i19++;
                }
                setMeasuredDimension(size, Math.max(paddingTop + ((Integer) linkedList.get(i18)).intValue() + mMTagPanel.getPaddingBottom(), this.f185998e));
                if (zIsFocused) {
                    d7 d7Var = this.f185997d;
                    d7Var.f367602d = mMTagPanel;
                    removeCallbacks(d7Var);
                    post(d7Var);
                }
            }
        }
    }

    public void setMaxLine(int i16) {
        if (i16 < 1) {
            i16 = 1;
        }
        this.f185999f = i16;
    }

    public MMTagPanelScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185997d = new d7(null);
        this.f185998e = 0;
        this.f185999f = 2;
    }
}
