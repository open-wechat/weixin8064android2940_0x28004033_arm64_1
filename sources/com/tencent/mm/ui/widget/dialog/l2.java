package com.tencent.mm.ui.widget.dialog;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class l2 extends RecyclerView.LayoutManager {
    public l2(i2 i2Var) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
        if (getItemCount() == 0) {
            return;
        }
        detachAndScrapAttachedViews(w2Var);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        ArrayList arrayList = new ArrayList(getItemCount());
        Rect rect = new Rect();
        int i16 = 0;
        for (int i17 = 0; i17 < getItemCount(); i17++) {
            View viewF = w2Var.f(i17);
            calculateItemDecorationsForChild(viewF, rect);
            i16 += rect.left + rect.right;
            arrayList.add(new Pair(viewF, Integer.valueOf(rect.left + rect.right)));
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, width - i16) / arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            measureChildWithMargins((View) pair.first, (width - iMax) - ((Integer) pair.second).intValue(), 0);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ((View) pair.first).getLayoutParams();
            addView((View) pair.first);
            int iIntValue = paddingLeft + ((Integer) pair.second).intValue() + iMax;
            layoutDecorated((View) pair.first, paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, iIntValue - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (((getHeight() - getPaddingTop()) - getPaddingBottom()) + paddingTop) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
            paddingLeft = iIntValue;
        }
    }
}
