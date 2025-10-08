package com.tencent.mm.plugin.finder.live.gift.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import k82.e;
import k82.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/gift/widget/FinderRandomAnimTextView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "", "dataList", "Loh5/f0;", "setDataList", "", "textSize", "setTextSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k82/e", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderRandomAnimTextView extends RecyclerView {
    public final LinkedList U1;
    public final e V1;
    public final x0 W1;
    public q2 X1;
    public float Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRandomAnimTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        LinkedList linkedList = new LinkedList();
        this.U1 = linkedList;
        e eVar = new e(this, linkedList);
        this.V1 = eVar;
        this.W1 = y0.b();
        this.Y1 = 17.0f;
        setLayoutManager(new LinearLayoutManager(getContext()));
        setVerticalFadingEdgeEnabled(false);
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setAdapter(eVar);
    }

    private final void setDataList(List<String> list) {
        LinkedList linkedList = this.U1;
        linkedList.clear();
        linkedList.addAll(list);
        this.V1.notifyItemRangeChanged(0, list.size());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void f1(int i16, int i17, LinkedList linkedList) {
        String strValueOf = String.valueOf(i16);
        String str = "";
        for (int i18 = 0; i18 < i17 - strValueOf.length(); i18++) {
            str = str + '0';
        }
        linkedList.add(str + strValueOf);
    }

    public final void g1(int i16) {
        int length = String.valueOf(i16).length();
        LinkedList linkedList = new LinkedList();
        f1(0, length, linkedList);
        for (int i17 = 0; i17 < 8; i17++) {
            f1(new Random().nextInt(i16), length, linkedList);
        }
        f1(i16, length, linkedList);
        setDataList(linkedList);
        this.X1 = l.d(this.W1, null, null, new f(this, null), 3, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q2 q2Var = this.X1;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        if (getChildCount() == 0) {
            super.onMeasure(i16, i17);
            return;
        }
        int childCount = getChildCount();
        int i18 = 0;
        int i19 = 0;
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            measureChild(childAt, i16, i17);
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            if (measuredHeight > i19) {
                i19 = measuredHeight;
            }
            if (measuredWidth > i18) {
                i18 = measuredWidth;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
    }

    public final void setTextSize(float f16) {
        this.Y1 = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRandomAnimTextView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        LinkedList linkedList = new LinkedList();
        this.U1 = linkedList;
        e eVar = new e(this, linkedList);
        this.V1 = eVar;
        this.W1 = y0.b();
        this.Y1 = 17.0f;
        setLayoutManager(new LinearLayoutManager(getContext()));
        setVerticalFadingEdgeEnabled(false);
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setAdapter(eVar);
    }
}
