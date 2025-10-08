package com.tencent.mm.plugin.topstory.ui.widget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.CustomViewPager;
import di5.l;
import di5.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.e2;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b-\u0010.RJ\u0010\r\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR4\u0010\u0016\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001c\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/topstory/ui/widget/TopStoryViewPager;", "Lcom/tencent/mm/ui/base/CustomViewPager;", "Ly45/e2;", "Lkotlin/Function5;", "Landroid/view/View;", "", "", "d", "Ldi5/s;", "getCanScrollCallback", "()Ldi5/s;", "setCanScrollCallback", "(Ldi5/s;)V", "canScrollCallback", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "e", "Ldi5/l;", "getInterceptCallback", "()Ldi5/l;", "setInterceptCallback", "(Ldi5/l;)V", "interceptCallback", "f", "Z", "getEnableDrag", "()Z", "setEnableDrag", "(Z)V", "enableDrag", "", "Landroid/graphics/RectF;", "g", "Ljava/util/List;", "getDisableDragArea", "()Ljava/util/List;", "setDisableDragArea", "(Ljava/util/List;)V", "disableDragArea", "isUseCustomScrollIntercept", "setUseCustomScrollIntercept", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ui-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class TopStoryViewPager extends CustomViewPager implements e2 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public s canScrollCallback;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public l interceptCallback;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean enableDrag;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public List disableDragArea;

    public TopStoryViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.enableDrag = true;
        this.disableDragArea = new ArrayList();
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager
    public boolean canScroll(View view, boolean z16, int i16, int i17, int i18) {
        boolean z17;
        s sVar = this.canScrollCallback;
        boolean zBooleanValue = sVar != null ? ((Boolean) sVar.v(view, Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18))).booleanValue() : true;
        Iterator it = this.disableDragArea.iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = false;
                break;
            }
            if (((RectF) it.next()).contains(i17, i18)) {
                z17 = true;
                break;
            }
        }
        if (m2.k()) {
            Objects.toString(view);
        }
        return zBooleanValue || !this.enableDrag || z17;
    }

    @Override // y45.e2
    public void d(int i16, int i17, int i18, int i19, View view) {
    }

    @Override // y45.e2
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
    }

    public final s getCanScrollCallback() {
        return this.canScrollCallback;
    }

    public final List<? extends RectF> getDisableDragArea() {
        return this.disableDragArea;
    }

    public final boolean getEnableDrag() {
        return this.enableDrag;
    }

    public final l getInterceptCallback() {
        return this.interceptCallback;
    }

    @Override // y45.e2
    public boolean m(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16) {
        if (((i18 != 0 || i16 >= 0) && (Math.abs(i18 - i26) >= 160 || i16 <= 0)) || i17 != 0) {
            return false;
        }
        setUnableDrag(false, true);
        m2.k();
        return true;
    }

    @Override // com.tencent.mm.ui.base.CustomViewPager, com.tencent.mm.ui.mogic.WxViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean bool;
        l lVar = this.interceptCallback;
        boolean zOnInterceptTouchEvent = (lVar == null || (bool = (Boolean) lVar.invoke(motionEvent)) == null) ? super.onInterceptTouchEvent(motionEvent) : bool.booleanValue();
        if (m2.k()) {
            MotionEvent.actionToString(motionEvent != null ? motionEvent.getAction() : -1);
        }
        return zOnInterceptTouchEvent;
    }

    public final void setCanScrollCallback(s sVar) {
        this.canScrollCallback = sVar;
    }

    public final void setDisableDragArea(List<? extends RectF> list) {
        o.g(list, "<set-?>");
        this.disableDragArea = list;
    }

    public final void setEnableDrag(boolean z16) {
        this.enableDrag = z16;
    }

    public final void setInterceptCallback(l lVar) {
        this.interceptCallback = lVar;
    }

    public final void setUseCustomScrollIntercept(boolean z16) {
    }
}
