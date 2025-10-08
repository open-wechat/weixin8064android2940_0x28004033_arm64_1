package com.tencent.mm.ui.halfscreen.custom;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import di5.a;
import di5.l;
import di5.p;
import k15.b1;
import k15.d1;
import k15.e1;
import k15.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONObject;
import ph5.c1;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00018B\u001d\b\u0007\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u00a2\u0006\u0004\b6\u00107R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR6\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR\u001b\u0010+\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u001e8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u00101\u001a\u00020.8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b/\u00100\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/WSHalfScreenDraggableLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "d", "Ldi5/l;", "getDragEnableBlock", "()Ldi5/l;", "setDragEnableBlock", "(Ldi5/l;)V", "dragEnableBlock", "Lkotlin/Function2;", "", "Loh5/f0;", "e", "Ldi5/p;", "getDragStatusBlock", "()Ldi5/p;", "setDragStatusBlock", "(Ldi5/p;)V", "dragStatusBlock", "Lkotlin/Function0;", "p", "Ldi5/a;", "getDragFinishInterceptor", "()Ldi5/a;", "setDragFinishInterceptor", "(Ldi5/a;)V", "dragFinishInterceptor", "", "q", "getDragTranslationListener", "setDragTranslationListener", "dragTranslationListener", "r", "getDragFullScreenListener", "setDragFullScreenListener", "dragFullScreenListener", "s", "Loh5/g;", "getPixelDensity", "()F", "pixelDensity", "getMSlideHeight", "mSlideHeight", "", "getMDialogHeight", "()I", "mDialogHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "k15/b1", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WSHalfScreenDraggableLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public l dragEnableBlock;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public p dragStatusBlock;

    /* renamed from: f, reason: collision with root package name */
    public View f195689f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f195690g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.customview.widget.l f195691h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f195692i;

    /* renamed from: m, reason: collision with root package name */
    public int f195693m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f195694n;

    /* renamed from: o, reason: collision with root package name */
    public int f195695o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public a dragFinishInterceptor;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public l dragTranslationListener;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public a dragFullScreenListener;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final g pixelDensity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WSHalfScreenDraggableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f195690g = (Activity) context;
        this.f195691h = new androidx.customview.widget.l(getContext(), this, new b1(this));
        this.pixelDensity = h.a(new d1(context));
    }

    public static final String a(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout) {
        String string = wSHalfScreenDraggableLayout.f195689f != null ? new JSONObject(c1.j(new oh5.l("visibleHeight", Float.valueOf((wSHalfScreenDraggableLayout.getMDialogHeight() - r0.getTop()) / wSHalfScreenDraggableLayout.getPixelDensity())), new oh5.l("screenHeight", Float.valueOf(wSHalfScreenDraggableLayout.f195693m / wSHalfScreenDraggableLayout.getPixelDensity())))).toString() : null;
        return string == null ? "" : string;
    }

    public static void e(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, int i16, int i17, long j16, a aVar, l lVar, a aVar2, int i18, Object obj) {
        long j17 = (i18 & 4) != 0 ? 200L : j16;
        a aVar3 = (i18 & 8) != 0 ? null : aVar;
        l lVar2 = (i18 & 16) != 0 ? null : lVar;
        a aVar4 = (i18 & 32) == 0 ? aVar2 : null;
        wSHalfScreenDraggableLayout.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(j17);
        f1 f1Var = new f1(wSHalfScreenDraggableLayout, lVar2);
        e1 e1Var = new e1(aVar3, wSHalfScreenDraggableLayout, aVar4, valueAnimatorOfInt, f1Var);
        valueAnimatorOfInt.addUpdateListener(f1Var);
        valueAnimatorOfInt.addListener(e1Var);
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMDialogHeight() {
        return getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getMSlideHeight() {
        return getMDialogHeight() * 0.3f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getPixelDensity() {
        return ((Number) ((n) this.pixelDensity).getValue()).floatValue();
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f195691h;
        boolean z16 = false;
        if (lVar != null && lVar.h(true)) {
            z16 = true;
        }
        if (z16) {
            invalidate();
        }
    }

    public final l getDragEnableBlock() {
        return this.dragEnableBlock;
    }

    public final a getDragFinishInterceptor() {
        return this.dragFinishInterceptor;
    }

    public final a getDragFullScreenListener() {
        return this.dragFullScreenListener;
    }

    public final p getDragStatusBlock() {
        return this.dragStatusBlock;
    }

    public final l getDragTranslationListener() {
        return this.dragTranslationListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r4, r0)
            di5.l r0 = r3.dragEnableBlock
            r1 = 0
            if (r0 == 0) goto L18
            java.lang.Object r0 = r0.invoke(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 != r2) goto L18
            goto L19
        L18:
            r2 = r1
        L19:
            if (r2 == 0) goto L24
            androidx.customview.widget.l r0 = r3.f195691h
            if (r0 == 0) goto L24
            boolean r4 = r0.t(r4)
            r1 = r4
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        View view = this.f195689f;
        if (view != null) {
            view.offsetTopAndBottom(this.f195695o);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        androidx.customview.widget.l lVar = this.f195691h;
        if (lVar == null) {
            return true;
        }
        lVar.m(event);
        return true;
    }

    public final void setDragEnableBlock(l lVar) {
        this.dragEnableBlock = lVar;
    }

    public final void setDragFinishInterceptor(a aVar) {
        this.dragFinishInterceptor = aVar;
    }

    public final void setDragFullScreenListener(a aVar) {
        this.dragFullScreenListener = aVar;
    }

    public final void setDragStatusBlock(p pVar) {
        this.dragStatusBlock = pVar;
    }

    public final void setDragTranslationListener(l lVar) {
        this.dragTranslationListener = lVar;
    }
}
