package com.tencent.mm.ui.halfscreen;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import di5.a;
import di5.l;
import j15.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\"B\u001d\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b \u0010!R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/HalfScreenPullDownCloseLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "d", "Ldi5/l;", "getDragEnableBlock", "()Ldi5/l;", "setDragEnableBlock", "(Ldi5/l;)V", "dragEnableBlock", "Lkotlin/Function0;", "i", "Ldi5/a;", "getDragFinishInterceptor", "()Ldi5/a;", "setDragFinishInterceptor", "(Ldi5/a;)V", "dragFinishInterceptor", "", "getMSlideHeight", "()F", "mSlideHeight", "", "getMDialogHeight", "()I", "mDialogHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "j15/e", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class HalfScreenPullDownCloseLayout extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f195635m = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public l dragEnableBlock;

    /* renamed from: e, reason: collision with root package name */
    public View f195637e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f195638f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.customview.widget.l f195639g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f195640h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public a dragFinishInterceptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfScreenPullDownCloseLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f195638f = (Activity) context;
        this.f195639g = new androidx.customview.widget.l(getContext(), this, new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMDialogHeight() {
        return getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getMSlideHeight() {
        return getMDialogHeight() * 0.3f;
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f195639g;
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
            androidx.customview.widget.l r0 = r3.f195639g
            if (r0 == 0) goto L24
            boolean r4 = r0.t(r4)
            r1 = r4
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.halfscreen.HalfScreenPullDownCloseLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        androidx.customview.widget.l lVar = this.f195639g;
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
}
