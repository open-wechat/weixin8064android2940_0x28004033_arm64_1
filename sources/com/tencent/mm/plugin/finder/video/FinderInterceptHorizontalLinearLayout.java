package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.oq;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0015\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderInterceptHorizontalLinearLayout;", "Landroid/widget/LinearLayout;", "", "f", "Z", "isHorizontalEvent", "()Z", "setHorizontalEvent", "(Z)V", "Lcom/tencent/mm/plugin/finder/view/oq;", "g", "Lcom/tencent/mm/plugin/finder/view/oq;", "getOnInterceptTouchEventCallback", "()Lcom/tencent/mm/plugin/finder/view/oq;", "setOnInterceptTouchEventCallback", "(Lcom/tencent/mm/plugin/finder/view/oq;)V", "onInterceptTouchEventCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderInterceptHorizontalLinearLayout extends LinearLayout {

    /* renamed from: d */
    public int f122799d;

    /* renamed from: e */
    public int f122800e;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isHorizontalEvent;

    /* renamed from: g, reason: from kotlin metadata */
    public oq onInterceptTouchEventCallback;

    /* renamed from: h */
    public final boolean f122803h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderInterceptHorizontalLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f122799d = -1;
        this.f122800e = -1;
        this.f122803h = ((Number) a20.f118939a.n0().p()).intValue() == 1;
    }

    public final oq getOnInterceptTouchEventCallback() {
        return this.onInterceptTouchEventCallback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f122799d = -1;
        this.f122800e = -1;
        this.isHorizontalEvent = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        StringBuilder sb6 = new StringBuilder("try intercept, ev: ");
        sb6.append(motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null);
        sb6.append(", x: ");
        sb6.append(motionEvent != null ? Float.valueOf(motionEvent.getX()) : null);
        sb6.append(", y: ");
        sb6.append(motionEvent != null ? Float.valueOf(motionEvent.getY()) : null);
        m2.j("FinderInterceptHorizontalLinearLayout", sb6.toString(), null);
        if (motionEvent != null && this.f122803h) {
            oq oqVar = this.onInterceptTouchEventCallback;
            if (oqVar != null && oqVar.a(motionEvent)) {
                this.isHorizontalEvent = true;
                return true;
            }
            if (motionEvent.getAction() == 0) {
                this.f122799d = (int) motionEvent.getX();
                this.f122800e = (int) motionEvent.getY();
                this.isHorizontalEvent = false;
                return super.onInterceptTouchEvent(motionEvent);
            }
            float x16 = motionEvent.getX();
            float f16 = x16 - this.f122799d;
            float y16 = motionEvent.getY() - this.f122800e;
            float fSqrt = (float) Math.sqrt((f16 * f16) + (y16 * y16));
            m2.j("FinderInterceptHorizontalLinearLayout", "intercept dis: " + fSqrt, null);
            if (fSqrt <= 4.0f || this.f122799d == -1 || this.f122800e == -1) {
                this.f122799d = (int) motionEvent.getX();
                this.f122800e = (int) motionEvent.getY();
                return super.onInterceptTouchEvent(motionEvent);
            }
            float fAbs = Math.abs(motionEvent.getX() - this.f122799d);
            float fAbs2 = Math.abs(motionEvent.getY() - this.f122800e);
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((g) ((n) a20.f119024f9).getValue()).p()).intValue();
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            boolean z16 = fAbs > fAbs2 / ((float) iIntValue);
            m2.j("FinderInterceptHorizontalLinearLayout", "intercept success, ev: " + motionEvent.getAction() + ", ret: " + z16, null);
            if (z16) {
                this.isHorizontalEvent = true;
            }
            this.f122799d = -1;
            this.f122800e = -1;
            return z16;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setHorizontalEvent(boolean z16) {
        this.isHorizontalEvent = z16;
    }

    public final void setOnInterceptTouchEventCallback(oq oqVar) {
        this.onInterceptTouchEventCallback = oqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderInterceptHorizontalLinearLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f122799d = -1;
        this.f122800e = -1;
        this.f122803h = ((Number) a20.f118939a.n0().p()).intValue() == 1;
    }
}
