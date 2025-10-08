package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.ui.kk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u000e8\u0006\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/ui/base/RequestDisallowScrollView;", "Landroidx/core/widget/NestedScrollView;", "", "M", "Z", "getTouchTop", "()Z", "setTouchTop", "(Z)V", "touchTop", "N", "getTouchBotom", "setTouchBotom", "touchBotom", "", "P", "I", "getLastPosY", "()I", "setLastPosY", "(I)V", "lastPosY", "Q", "getLastPosX", "setLastPosX", "lastPosX", "R", "getLimit", "limit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RequestDisallowScrollView extends NestedScrollView {
    public final String K;
    public final int L;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean touchTop;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean touchBotom;

    /* renamed from: P, reason: from kotlin metadata */
    public int lastPosY;

    /* renamed from: Q, reason: from kotlin metadata */
    public int lastPosX;

    /* renamed from: R, reason: from kotlin metadata */
    public final int limit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestDisallowScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.K = "RequestDisallowScrollView";
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : 8;
        this.L = scaledTouchSlop;
        this.limit = scaledTouchSlop;
    }

    public final int getLastPosX() {
        return this.lastPosX;
    }

    public final int getLastPosY() {
        return this.lastPosY;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final boolean getTouchBotom() {
        return this.touchBotom;
    }

    public final boolean getTouchTop() {
        return this.touchTop;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int action = ev5.getAction();
        String str = this.K;
        if (action == 0) {
            View childAt = getChildAt(0);
            int height = getHeight();
            int scrollY = getScrollY();
            int height2 = childAt.getHeight();
            int i16 = this.limit;
            this.touchTop = scrollY <= i16;
            this.touchBotom = height + scrollY >= height2 - i16;
            this.lastPosY = (int) ev5.getY();
            this.lastPosX = (int) ev5.getX();
            kk.c(str, "intercept down touchTop: " + this.touchTop + ", touchBottom: " + this.touchBotom + ", x: " + this.lastPosX + ", y: " + this.lastPosY, new Object[0]);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            if (action == 2 || action == 3) {
                int y16 = (int) ev5.getY();
                int x16 = (int) ev5.getX();
                int iAbs = Math.abs(x16 - this.lastPosX);
                int iAbs2 = Math.abs(y16 - this.lastPosY);
                boolean z16 = iAbs > iAbs2;
                kk.c(str, "intercept move x: " + x16 + ", y: " + y16 + ", dis: " + Math.max(iAbs, iAbs2), new Object[0]);
                return Math.abs(Math.max(iAbs, iAbs2)) < this.L ? super.onInterceptTouchEvent(ev5) : !z16;
            }
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int action = ev5.getAction();
        boolean z16 = true;
        if (action != 2 && action != 3) {
            z16 = false;
        }
        if (z16) {
            int y16 = (int) ev5.getY();
            kk.c(this.K, "move top: " + this.touchTop + ", bottom: " + this.touchBotom + ", dy: " + (y16 - this.lastPosY), new Object[0]);
            if (this.touchTop && y16 - this.lastPosY > 0) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            if (this.touchBotom && y16 - this.lastPosY < 0) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
        }
        return super.onTouchEvent(ev5);
    }

    public final void setLastPosX(int i16) {
        this.lastPosX = i16;
    }

    public final void setLastPosY(int i16) {
        this.lastPosY = i16;
    }

    public final void setTouchBotom(boolean z16) {
        this.touchBotom = z16;
    }

    public final void setTouchTop(boolean z16) {
        this.touchTop = z16;
    }
}
