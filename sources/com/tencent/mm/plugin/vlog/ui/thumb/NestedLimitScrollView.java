package com.tencent.mm.plugin.vlog.ui.thumb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import g4.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r75.a0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0015\u0010\u0016B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0015\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/NestedLimitScrollView;", "Landroid/widget/FrameLayout;", "Lg4/j0;", "", "", "f", "I", "getLeftLimit", "()I", "setLeftLimit", "(I)V", "leftLimit", "g", "getRightLimit", "setRightLimit", "rightLimit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class NestedLimitScrollView extends FrameLayout implements j0, a0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f165988d;

    /* renamed from: e, reason: collision with root package name */
    public View f165989e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int leftLimit;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int rightLimit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedLimitScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165988d = "MicroMsg.ThumbCropView";
        this.f165989e = getChildCount() > 0 ? getChildAt(0) : null;
    }

    @Override // g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        m2.j(this.f165988d, "onStartNestedScroll: ", null);
        return i16 == 1;
    }

    @Override // g4.j0
    public void e(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        m2.j(this.f165988d, "onNestedScrollAccepted: ", null);
    }

    @Override // g4.j0
    public void g(View target, int i16) {
        o.g(target, "target");
        m2.j(this.f165988d, "onStopNestedScroll: ", null);
    }

    public final int getLeftLimit() {
        return this.leftLimit;
    }

    public final int getRightLimit() {
        return this.rightLimit;
    }

    @Override // g4.j0
    public void j(View target, int i16, int i17, int i18, int i19, int i26) {
        o.g(target, "target");
        m2.j(this.f165988d, "onNestedScroll: " + i16 + ", " + i18 + ", " + getScrollX(), null);
        int scrollX = getScrollX() + i18;
        int i27 = this.rightLimit;
        if (scrollX > i27) {
            setScrollX(i27);
            return;
        }
        int scrollX2 = getScrollX() + i18;
        int i28 = this.leftLimit;
        if (scrollX2 < (-i28)) {
            setScrollX(-i28);
        } else {
            setScrollX(getScrollX() + i18);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        this.f165989e = getChildCount() > 0 ? getChildAt(0) : null;
        super.onFinishInflate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        View view = this.f165989e;
        if (view != null) {
            view.getWidth();
        }
    }

    @Override // g4.j0
    public void s(View target, int i16, int i17, int[] comsumed, int i18) {
        int scrollX;
        o.g(target, "target");
        o.g(comsumed, "comsumed");
        m2.j(this.f165988d, "onNestedPreScroll: " + i16 + ", " + getScrollX(), null);
        if (i16 <= 0 || getScrollX() >= 0) {
            if (i16 >= 0 || getScrollX() <= 0) {
                i16 = 0;
            } else if (getScrollX() + i16 < 0) {
                scrollX = getScrollX();
                i16 = -scrollX;
            }
        } else if (getScrollX() + i16 > 0) {
            scrollX = getScrollX();
            i16 = -scrollX;
        }
        comsumed[0] = i16;
        setScrollX(getScrollX() + comsumed[0]);
        comsumed[1] = i17;
    }

    public final void setLeftLimit(int i16) {
        this.leftLimit = i16;
    }

    public final void setRightLimit(int i16) {
        this.rightLimit = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedLimitScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
