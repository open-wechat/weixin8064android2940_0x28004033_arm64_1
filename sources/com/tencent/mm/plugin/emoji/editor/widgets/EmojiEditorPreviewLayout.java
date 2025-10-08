package com.tencent.mm.plugin.emoji.editor.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import ji5.k;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.x0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\b\u001a\u00020\u0002R(\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorPreviewLayout;", "Landroid/view/ViewGroup;", "Landroid/graphics/Rect;", "bounds", "Loh5/f0;", "setFitBounds", "rect", "setVideoClipBounds", "getInvisibleBounds", "<set-?>", "g", "Landroid/graphics/Rect;", "getVideoClipBounds", "()Landroid/graphics/Rect;", "videoClipBounds", "h", "getVisibleBounds", "visibleBounds", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiEditorPreviewLayout extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public float f92101d;

    /* renamed from: e, reason: collision with root package name */
    public float f92102e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f92103f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Rect videoClipBounds;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Rect visibleBounds;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiEditorPreviewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.videoClipBounds == null) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(this.visibleBounds);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final Rect getInvisibleBounds() {
        if (getChildCount() <= 0) {
            return new Rect();
        }
        View childAt = getChildAt(0);
        return new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
    }

    public final Rect getVideoClipBounds() {
        return this.videoClipBounds;
    }

    public final Rect getVisibleBounds() {
        return this.visibleBounds;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        k kVarL = p.l(0, getChildCount());
        ArrayList<View> arrayList = new ArrayList(d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(getChildAt(((x0) it).b()));
        }
        for (View view : arrayList) {
            int paddingTop = getPaddingTop() + i17 + ((int) ((((i19 - i17) - getPaddingTop()) - getPaddingBottom()) * 0.45f));
            int paddingLeft = getPaddingLeft() + i16 + (((i18 - getPaddingRight()) - (getPaddingLeft() + i16)) / 2);
            Rect rect = this.f92103f;
            Rect rect2 = this.visibleBounds;
            if (rect != null) {
                o.d(rect);
                rect2.set(rect);
                view.layout(rect.left, rect.top, rect.right, rect.bottom);
            } else {
                Rect rect3 = this.videoClipBounds;
                if (rect3 != null) {
                    o.d(rect3);
                    float measuredWidth = view.getMeasuredWidth() / this.f92101d;
                    int iWidth = ((int) (rect3.width() * measuredWidth)) / 2;
                    int iHeight = ((int) (rect3.height() * measuredWidth)) / 2;
                    rect2.set(paddingLeft - iWidth, paddingTop - iHeight, iWidth + paddingLeft, iHeight + paddingTop);
                    int iWidth2 = (int) ((paddingLeft - (rect2.width() / 2.0f)) - (rect3.left * measuredWidth));
                    int iHeight2 = (int) ((paddingTop - (rect2.height() / 2.0f)) - (rect3.top * measuredWidth));
                    view.layout(iWidth2, iHeight2, view.getMeasuredWidth() + iWidth2, view.getMeasuredHeight() + iHeight2);
                } else {
                    rect2.set(paddingLeft - (view.getMeasuredWidth() / 2), paddingTop - (view.getMeasuredHeight() / 2), paddingLeft + (view.getMeasuredWidth() / 2), paddingTop + (view.getMeasuredHeight() / 2));
                    view.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0091 A[LOOP:0: B:17:0x008b->B:19:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa A[LOOP:1: B:21:0x00a4->B:23:0x00aa, LOOP_END] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            super.onMeasure(r5, r6)
            int r5 = r4.getMeasuredWidth()
            int r6 = r4.getPaddingLeft()
            int r5 = r5 - r6
            int r6 = r4.getPaddingRight()
            int r5 = r5 - r6
            android.graphics.Rect r6 = r4.videoClipBounds
            if (r6 == 0) goto L40
            kotlin.jvm.internal.o.d(r6)
            int r0 = r6.width()
            int r1 = r6.height()
            if (r0 >= r1) goto L30
            int r0 = r6.width()
            float r0 = (float) r0
            int r1 = r6.height()
            float r1 = (float) r1
            float r5 = (float) r5
            float r1 = r1 / r5
            float r0 = r0 / r1
            int r5 = (int) r0
        L30:
            float r5 = (float) r5
            int r6 = r6.width()
            float r6 = (float) r6
            float r5 = r5 / r6
            float r6 = r4.f92101d
            float r6 = r6 * r5
            int r6 = (int) r6
            float r0 = r4.f92102e
            float r0 = r0 * r5
            int r5 = (int) r0
            goto L61
        L40:
            android.graphics.Rect r6 = r4.f92103f
            if (r6 == 0) goto L55
            kotlin.jvm.internal.o.d(r6)
            int r5 = r6.width()
            android.graphics.Rect r6 = r4.f92103f
            kotlin.jvm.internal.o.d(r6)
            int r6 = r6.height()
            goto L69
        L55:
            float r6 = r4.f92101d
            float r0 = r4.f92102e
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto L65
            float r1 = (float) r5
            float r0 = r0 / r1
            float r6 = r6 / r0
            int r6 = (int) r6
        L61:
            r3 = r6
            r6 = r5
            r5 = r3
            goto L69
        L65:
            float r1 = (float) r5
            float r6 = r6 / r1
            float r0 = r0 / r6
            int r6 = (int) r0
        L69:
            r0 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r0)
            r0 = 0
            int r1 = r4.getChildCount()
            ji5.k r0 = ji5.p.l(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = ph5.d0.q(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L8b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La0
            r2 = r0
            ph5.x0 r2 = (ph5.x0) r2
            int r2 = r2.b()
            android.view.View r2 = r4.getChildAt(r2)
            r1.add(r2)
            goto L8b
        La0:
            java.util.Iterator r0 = r1.iterator()
        La4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r0.next()
            android.view.View r1 = (android.view.View) r1
            r1.measure(r5, r6)
            goto La4
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout.onMeasure(int, int):void");
    }

    public final void setFitBounds(Rect rect) {
        this.f92103f = rect;
        requestLayout();
    }

    public final void setVideoClipBounds(Rect rect) {
        this.videoClipBounds = rect;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiEditorPreviewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.visibleBounds = new Rect();
    }
}
