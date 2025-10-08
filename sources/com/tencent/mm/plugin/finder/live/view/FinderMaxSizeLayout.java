package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import wq4.jp1;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B!\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0018\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderMaxSizeLayout;", "Landroid/widget/FrameLayout;", "", "maxWidth", "Loh5/f0;", "setMaxWidth", "getMaxWidth", "getMaxHeight", "", "e", "Z", "getDisallowInterceptTouch", "()Z", "setDisallowInterceptTouch", "(Z)V", "disallowInterceptTouch", "f", "getForbidHorizontalScroll", "setForbidHorizontalScroll", "forbidHorizontalScroll", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderMaxSizeLayout extends FrameLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f109750n = 0;

    /* renamed from: d */
    public final String f109751d;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean disallowInterceptTouch;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean forbidHorizontalScroll;

    /* renamed from: g */
    public int f109754g;

    /* renamed from: h */
    public int f109755h;

    /* renamed from: i */
    public int f109756i;

    /* renamed from: m */
    public int f109757m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMaxSizeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f109751d = "Finder.FinderMaxSizeLayout";
        a(attrs, 0);
    }

    public final void a(AttributeSet attributeSet, int i16) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, v52.j5.f378532i, i16, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f109754g = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.f109755h = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            com.tencent.mm.sdk.platformtools.m2.j(this.f109751d, "[initAttribute],maxHeight:" + this.f109754g + ", maxWidth:" + this.f109755h, null);
        }
    }

    public final void b(int i16, boolean z16) {
        kotlinx.coroutines.flow.i2 i2Var;
        jp1 jp1Var;
        this.f109754g = i16;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        boolean z17 = false;
        int integer = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0 : jp1Var.getInteger(37);
        boolean zY = ah0.v.y(integer, 65536);
        boolean z18 = getContext().getResources().getConfiguration().orientation == 2;
        zd2.e0 e0Var = (zd2.e0) ncVar.i(zd2.e0.class);
        if (e0Var != null && (i2Var = e0Var.f443730f) != null && ((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue()) {
            z17 = true;
        }
        String str = "flag = " + integer + ", check = " + zY + ", isLandScape = " + z18 + ", isBoxLive = " + z17;
        String str2 = this.f109751d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (zY && !z18 && z16) {
            this.f109754g = i16 / 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[setMaxHeight],maxHeight:" + this.f109754g + ", maxWidth:" + this.f109755h, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(this.disallowInterceptTouch);
        if (this.forbidHorizontalScroll) {
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                this.f109756i = (int) motionEvent.getX();
                this.f109757m = (int) motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                int x16 = (int) motionEvent.getX();
                if (Math.abs(x16 - this.f109756i) > Math.abs(((int) motionEvent.getY()) - this.f109757m)) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f109751d, " canScrollHorizontally: " + canScrollHorizontally(this.f109756i - x16), null);
                    getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(this.f109756i - x16));
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean getDisallowInterceptTouch() {
        return this.disallowInterceptTouch;
    }

    public final boolean getForbidHorizontalScroll() {
        return this.forbidHorizontalScroll;
    }

    /* renamed from: getMaxHeight, reason: from getter */
    public final int getF109754g() {
        return this.f109754g;
    }

    /* renamed from: getMaxWidth, reason: from getter */
    public final int getF109755h() {
        return this.f109755h;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f109754g;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE);
        }
        int i19 = this.f109755h;
        if (i19 > 0) {
            i16 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
        }
        super.onMeasure(i16, i17);
    }

    public final void setDisallowInterceptTouch(boolean z16) {
        this.disallowInterceptTouch = z16;
    }

    public final void setForbidHorizontalScroll(boolean z16) {
        this.forbidHorizontalScroll = z16;
    }

    public final void setMaxWidth(int i16) {
        this.f109755h = i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f109751d, "[setMaxWidth],maxHeight:" + this.f109754g + ", maxWidth:" + i16, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMaxSizeLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f109751d = "Finder.FinderMaxSizeLayout";
        a(attrs, i16);
    }
}
