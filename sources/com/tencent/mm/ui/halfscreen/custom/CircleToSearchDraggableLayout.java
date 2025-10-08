package com.tencent.mm.ui.halfscreen.custom;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.customview.widget.l;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.p;
import fi5.d;
import k15.f;
import k15.g;
import k15.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.x;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00013B\u001d\b\u0007\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102R8\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u0014\u0010,\u001a\u00020)8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010+\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/custom/CircleToSearchDraggableLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function2;", "", "Loh5/f0;", "d", "Ldi5/p;", "getDragStatusBlock", "()Ldi5/p;", "setDragStatusBlock", "(Ldi5/p;)V", "dragStatusBlock", "", "e", "F", "getCurVisiblePercent", "()F", "setCurVisiblePercent", "(F)V", "curVisiblePercent", "Lkotlin/Function0;", "", "n", "Ldi5/a;", "getDragFinishInterceptor", "()Ldi5/a;", "setDragFinishInterceptor", "(Ldi5/a;)V", "dragFinishInterceptor", "Lkotlin/Function1;", "o", "Ldi5/l;", "getDragTranslationListener", "()Ldi5/l;", "setDragTranslationListener", "(Ldi5/l;)V", "dragTranslationListener", "p", "getDragFullScreenListener", "setDragFullScreenListener", "dragFullScreenListener", "", "getMDialogHeight", "()I", "mDialogHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "k15/f", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CircleToSearchDraggableLayout extends FrameLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f195661q = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public p dragStatusBlock;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public float curVisiblePercent;

    /* renamed from: f, reason: collision with root package name */
    public View f195664f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f195665g;

    /* renamed from: h, reason: collision with root package name */
    public l f195666h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f195667i;

    /* renamed from: m, reason: collision with root package name */
    public int f195668m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public a dragFinishInterceptor;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public di5.l dragTranslationListener;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public a dragFullScreenListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleToSearchDraggableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f195665g = (Activity) context;
        this.f195666h = new l(getContext(), this, new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMDialogHeight() {
        return getHeight();
    }

    public final void b(float f16, float f17, a aVar) {
        p pVar = this.dragStatusBlock;
        if (pVar != null) {
            pVar.invoke("STATE_WILL_CHANGE_HEIGHT", String.valueOf(this.curVisiblePercent));
        }
        int iB = d.b(getMDialogHeight() * f16);
        View view = this.f195664f;
        if (view != null) {
            v.V(new j(view.getTop(), getMDialogHeight() - iB, d.c(f17 * 1000), this, null, new g(this, f16, aVar)));
        }
    }

    public final boolean c(View view, int i16, int i17) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i18 = iArr[0];
        int i19 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i18;
        int measuredHeight = view.getMeasuredHeight() + i19;
        if (i18 <= i16 && i16 <= measuredWidth) {
            if (i19 <= i17 && i17 <= measuredHeight) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        l lVar = this.f195666h;
        boolean z16 = false;
        if (lVar != null && lVar.h(true)) {
            z16 = true;
        }
        if (z16) {
            invalidate();
        }
    }

    public final float getCurVisiblePercent() {
        return this.curVisiblePercent;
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

    public final di5.l getDragTranslationListener() {
        return this.dragTranslationListener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        l lVar;
        o.g(event, "event");
        if (!c(this.f195664f, (int) event.getRawX(), (int) event.getRawY())) {
            return true;
        }
        if ((this.curVisiblePercent <= 0.9d || event.getY() < x.a(getContext(), 168.0f)) && (lVar = this.f195666h) != null) {
            return lVar.t(event);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        View view = this.f195664f;
        if (view != null) {
            view.offsetTopAndBottom(this.f195668m);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (c(this.f195664f, (int) event.getRawX(), (int) event.getRawY())) {
            try {
                l lVar = this.f195666h;
                if (lVar == null) {
                    return true;
                }
                lVar.m(event);
                return true;
            } catch (Throwable th6) {
                m2.n("CircleToSearchDraggableLayout", th6, "", new Object[0]);
            }
        }
        return false;
    }

    public final void setCurVisiblePercent(float f16) {
        this.curVisiblePercent = f16;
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

    public final void setDragTranslationListener(di5.l lVar) {
        this.dragTranslationListener = lVar;
    }
}
