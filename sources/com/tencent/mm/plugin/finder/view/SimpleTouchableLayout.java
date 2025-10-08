package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0005MU6=EB\u001b\b\u0016\u0012\u0006\u0010w\u001a\u00020v\u0012\b\u0010y\u001a\u0004\u0018\u00010x\u00a2\u0006\u0004\bz\u0010{B#\b\u0016\u0012\u0006\u0010w\u001a\u00020v\u0012\b\u0010y\u001a\u0004\u0018\u00010x\u0012\u0006\u0010|\u001a\u00020\u000b\u00a2\u0006\u0004\bz\u0010}J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eJ\u001a\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0011R\"\u0010\u0017\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\"\u0010*\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR2\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R2\u00105\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b\b\u0010;R$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010L\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010T\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[RF\u0010e\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u000e\u0018\u00010]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dRB\u0010i\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u000e\u0018\u00010]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bf\u0010`\u001a\u0004\bg\u0010b\"\u0004\bh\u0010dR*\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010j8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010r\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\br\u0010\u0016\u001a\u0004\br\u0010\u0018\"\u0004\bs\u0010\u001aR\"\u0010t\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bt\u0010\u0016\u001a\u0004\bt\u0010\u0018\"\u0004\bu\u0010\u001a\u00a8\u0006~"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/SimpleTouchableLayout;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/view/p0;", "Lcom/tencent/mm/plugin/finder/view/o0;", "Lcom/tencent/mm/plugin/finder/view/u;", "Landroid/view/View$OnLongClickListener;", "l", "Loh5/f0;", "setOnLongClickListener", "Landroid/view/View$OnClickListener;", "setOnClickListener", "", "longPressTimeout", "setLongPressTimeout", "", "needConsiderDoubleClickDis", "setNeedConsiderDoubleClickDis", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "callback", "setFastClick", "d", "Z", "isEnableTouch", "()Z", "setEnableTouch", "(Z)V", "e", "isEnableFling", "setEnableFling", "Lcom/tencent/mm/plugin/finder/view/r0;", "g", "Loh5/g;", "getTouchDetector", "()Lcom/tencent/mm/plugin/finder/view/r0;", "touchDetector", "i", "getSimultaneousLongPressDetector", "simultaneousLongPressDetector", "m", "getInterceptTouch", "setInterceptTouch", "interceptTouch", "n", "Ldi5/l;", "getOnScaleDetector", "()Ldi5/l;", "setOnScaleDetector", "(Ldi5/l;)V", "onScaleDetector", "o", "getOnSpeedChangeDetector", "setOnSpeedChangeDetector", "onSpeedChangeDetector", "Lcom/tencent/mm/plugin/finder/view/pq;", "p", "Lcom/tencent/mm/plugin/finder/view/pq;", "getOnLongClickListener", "()Lcom/tencent/mm/plugin/finder/view/pq;", "(Lcom/tencent/mm/plugin/finder/view/pq;)V", "onLongClickListener", "Lcom/tencent/mm/plugin/finder/view/qq;", "q", "Lcom/tencent/mm/plugin/finder/view/qq;", "getOnSimultaneouslyLongPressListener", "()Lcom/tencent/mm/plugin/finder/view/qq;", "setOnSimultaneouslyLongPressListener", "(Lcom/tencent/mm/plugin/finder/view/qq;)V", "onSimultaneouslyLongPressListener", "Lcom/tencent/mm/plugin/finder/view/rq;", "r", "Lcom/tencent/mm/plugin/finder/view/rq;", "getOnSingleClickListener", "()Lcom/tencent/mm/plugin/finder/view/rq;", "setOnSingleClickListener", "(Lcom/tencent/mm/plugin/finder/view/rq;)V", "onSingleClickListener", "Lcom/tencent/mm/plugin/finder/view/nq;", "s", "Lcom/tencent/mm/plugin/finder/view/nq;", "getOnDoubleClickListener", "()Lcom/tencent/mm/plugin/finder/view/nq;", "setOnDoubleClickListener", "(Lcom/tencent/mm/plugin/finder/view/nq;)V", "onDoubleClickListener", "Lcom/tencent/mm/plugin/finder/view/oq;", "t", "Lcom/tencent/mm/plugin/finder/view/oq;", "getOnInterceptTouchEventCallback", "()Lcom/tencent/mm/plugin/finder/view/oq;", "setOnInterceptTouchEventCallback", "(Lcom/tencent/mm/plugin/finder/view/oq;)V", "onInterceptTouchEventCallback", "Lkotlin/Function4;", "", "u", "Ldi5/r;", "getOnScrollListener", "()Ldi5/r;", "setOnScrollListener", "(Ldi5/r;)V", "onScrollListener", BaseSwitches.V, "getOnFlingListener", "setOnFlingListener", "onFlingListener", "Lkotlin/Function0;", "w", "Ldi5/a;", "getOnTouchEventUpOrCancel", "()Ldi5/a;", "setOnTouchEventUpOrCancel", "(Ldi5/a;)V", "onTouchEventUpOrCancel", "isEnableScale", "setEnableScale", "isEnableOverScroll", "setEnableOverScroll", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class SimpleTouchableLayout extends FrameLayout implements p0, o0, u {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isEnableTouch;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isEnableFling;

    /* renamed from: f */
    public boolean f123750f;

    /* renamed from: g, reason: from kotlin metadata */
    public final oh5.g touchDetector;

    /* renamed from: h */
    public boolean f123752h;

    /* renamed from: i, reason: from kotlin metadata */
    public final oh5.g simultaneousLongPressDetector;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean interceptTouch;

    /* renamed from: n, reason: from kotlin metadata */
    public di5.l onScaleDetector;

    /* renamed from: o, reason: from kotlin metadata */
    public di5.l onSpeedChangeDetector;

    /* renamed from: p, reason: from kotlin metadata */
    public pq onLongClickListener;

    /* renamed from: q, reason: from kotlin metadata */
    public qq onSimultaneouslyLongPressListener;

    /* renamed from: r, reason: from kotlin metadata */
    public rq onSingleClickListener;

    /* renamed from: s, reason: from kotlin metadata */
    public nq onDoubleClickListener;

    /* renamed from: t, reason: from kotlin metadata */
    public oq onInterceptTouchEventCallback;

    /* renamed from: u, reason: from kotlin metadata */
    public di5.r onScrollListener;

    /* renamed from: v */
    public di5.r onFlingListener;

    /* renamed from: w, reason: from kotlin metadata */
    public di5.a onTouchEventUpOrCancel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleTouchableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.isEnableTouch = true;
        this.isEnableFling = true;
        this.touchDetector = oh5.h.a(new xq(this));
        this.simultaneousLongPressDetector = oh5.h.a(new wq(this));
        setEnableFling(false);
        setEnableOverScroll(false);
        setEnableScale(false);
    }

    private final r0 getSimultaneousLongPressDetector() {
        return (r0) this.simultaneousLongPressDetector.getValue();
    }

    private final r0 getTouchDetector() {
        return (r0) this.touchDetector.getValue();
    }

    public final void a(boolean z16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f123750f = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TouchableLayout", "setDisableCustomGesture " + z16 + ' ' + source, null);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return this.isEnableTouch;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        return this.isEnableTouch;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x00f4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.SimpleTouchableLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean getInterceptTouch() {
        return this.interceptTouch;
    }

    public final nq getOnDoubleClickListener() {
        return this.onDoubleClickListener;
    }

    public final di5.r getOnFlingListener() {
        return this.onFlingListener;
    }

    public final oq getOnInterceptTouchEventCallback() {
        return this.onInterceptTouchEventCallback;
    }

    public final pq getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final di5.l getOnScaleDetector() {
        return this.onScaleDetector;
    }

    public final di5.r getOnScrollListener() {
        return this.onScrollListener;
    }

    public final qq getOnSimultaneouslyLongPressListener() {
        return this.onSimultaneouslyLongPressListener;
    }

    public final rq getOnSingleClickListener() {
        return this.onSingleClickListener;
    }

    public final di5.l getOnSpeedChangeDetector() {
        return this.onSpeedChangeDetector;
    }

    public final di5.a getOnTouchEventUpOrCancel() {
        return this.onTouchEventUpOrCancel;
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onDoubleTap(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        nq nqVar = this.onDoubleClickListener;
        if (nqVar != null) {
            return nqVar.a(this, e16);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return this.onDoubleClickListener != null;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return (this.onSingleClickListener == null || this.onDoubleClickListener == null || this.onLongClickListener == null) ? false : true;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onFling(MotionEvent e16, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e16, "e1");
        kotlin.jvm.internal.o.g(e26, "e2");
        di5.r rVar = this.onFlingListener;
        return (rVar != null ? ((Boolean) rVar.E(e16, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue() : false) || this.isEnableFling;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        oq oqVar = this.onInterceptTouchEventCallback;
        boolean z16 = false;
        if (oqVar != null && oqVar.a(ev5)) {
            z16 = true;
        }
        ev5.getAction();
        if (z16) {
            return true;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev5);
        ev5.getAction();
        return zOnInterceptTouchEvent;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public void onLongPress(MotionEvent e16) {
        View.OnLongClickListener onLongClickListener;
        kotlin.jvm.internal.o.g(e16, "e");
        pq pqVar = this.onLongClickListener;
        if (pqVar == null || (onLongClickListener = ((uq) pqVar).f125149a) == null) {
            return;
        }
        onLongClickListener.onLongClick(this);
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        di5.r rVar = this.onScrollListener;
        if (rVar != null) {
            return ((Boolean) rVar.E(motionEvent, motionEvent2, Float.valueOf(f16), Float.valueOf(f17))).booleanValue();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        rq rqVar = this.onSingleClickListener;
        if (rqVar != null) {
            return rqVar.a(this, e16);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onSingleTapUp(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!this.isEnableTouch) {
            return false;
        }
        getId();
        event.getAction();
        boolean z16 = super.onTouchEvent(event) || getTouchDetector().a(event) || this.interceptTouch;
        if (event.getAction() == 1 || event.getAction() == 3) {
            requestDisallowInterceptTouchEvent(false);
            di5.a aVar = this.onTouchEventUpOrCancel;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (this.interceptTouch) {
            requestDisallowInterceptTouchEvent(true);
        } else {
            requestDisallowInterceptTouchEvent(false);
        }
        getId();
        event.getAction();
        return z16;
    }

    public void setEnableFling(boolean z16) {
        this.isEnableFling = z16;
    }

    public void setEnableOverScroll(boolean z16) {
    }

    public void setEnableScale(boolean z16) {
    }

    public void setEnableTouch(boolean z16) {
        this.isEnableTouch = z16;
    }

    public final void setFastClick(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        getTouchDetector().f124879j = new sq(callback);
    }

    public final void setInterceptTouch(boolean z16) {
        this.interceptTouch = z16;
    }

    public final void setLongPressTimeout(int i16) {
        getTouchDetector().f124876g = i16;
    }

    public final void setNeedConsiderDoubleClickDis(boolean z16) {
        getTouchDetector().f124891v = z16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onSingleClickListener = new tq(onClickListener);
    }

    public final void setOnDoubleClickListener(nq nqVar) {
        this.onDoubleClickListener = nqVar;
    }

    public final void setOnFlingListener(di5.r rVar) {
        this.onFlingListener = rVar;
    }

    public final void setOnInterceptTouchEventCallback(oq oqVar) {
        this.onInterceptTouchEventCallback = oqVar;
    }

    public final void setOnLongClickListener(pq pqVar) {
        this.onLongClickListener = pqVar;
    }

    public final void setOnScaleDetector(di5.l lVar) {
        this.onScaleDetector = lVar;
    }

    public final void setOnScrollListener(di5.r rVar) {
        this.onScrollListener = rVar;
    }

    public final void setOnSimultaneouslyLongPressListener(qq qqVar) {
        this.onSimultaneouslyLongPressListener = qqVar;
    }

    public final void setOnSingleClickListener(rq rqVar) {
        this.onSingleClickListener = rqVar;
    }

    public final void setOnSpeedChangeDetector(di5.l lVar) {
        this.onSpeedChangeDetector = lVar;
    }

    public final void setOnTouchEventUpOrCancel(di5.a aVar) {
        this.onTouchEventUpOrCancel = aVar;
    }

    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return this.onLongClickListener != null && this.f123752h;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = new uq(onLongClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleTouchableLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.isEnableTouch = true;
        this.isEnableFling = true;
        this.touchDetector = oh5.h.a(new xq(this));
        this.simultaneousLongPressDetector = oh5.h.a(new wq(this));
        setEnableFling(false);
        setEnableOverScroll(false);
        setEnableScale(false);
    }
}
