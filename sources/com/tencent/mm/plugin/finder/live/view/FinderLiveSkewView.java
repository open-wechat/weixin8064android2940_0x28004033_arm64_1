package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveSkewView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveSkewView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final float f109727d;

    /* renamed from: e, reason: collision with root package name */
    public final float f109728e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f109729f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f109730g;

    /* renamed from: h, reason: collision with root package name */
    public final Matrix f109731h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveSkewView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        Matrix matrix = new Matrix();
        this.f109731h = matrix;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v52.j5.f378530g);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f109727d = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            this.f109728e = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
            this.f109729f = typedArrayObtainStyledAttributes.getDrawable(2);
            typedArrayObtainStyledAttributes.recycle();
        }
        matrix.setSkew(this.f109727d, this.f109728e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r6) {
        /*
            r5 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r6, r0)
            r6.save()
            float r0 = r5.f109727d
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r3
        L14:
            r4 = 0
            if (r0 == 0) goto L21
            float r0 = r5.f109728e
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1e
            goto L1f
        L1e:
            r2 = r3
        L1f:
            if (r2 != 0) goto L52
        L21:
            android.graphics.drawable.Drawable r0 = r5.f109729f
            if (r0 == 0) goto L52
            android.graphics.Bitmap r1 = r5.f109730g
            if (r1 != 0) goto L52
            int r1 = r5.getMeasuredWidth()
            int r2 = r5.getMeasuredHeight()
            r0.setBounds(r3, r3, r1, r2)
            boolean r1 = r0 instanceof android.graphics.drawable.GradientDrawable
            if (r1 == 0) goto L4c
            if (r1 == 0) goto L3e
            r1 = r0
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            goto L3f
        L3e:
            r1 = r4
        L3f:
            if (r1 == 0) goto L4c
            int r2 = r5.getMeasuredWidth()
            int r3 = r5.getMeasuredHeight()
            r1.setSize(r2, r3)
        L4c:
            android.graphics.Bitmap r0 = ah0.v.n(r0)
            r5.f109730g = r0
        L52:
            android.graphics.Bitmap r0 = r5.f109730g
            if (r0 == 0) goto L5b
            android.graphics.Matrix r1 = r5.f109731h
            r6.drawBitmap(r0, r1, r4)
        L5b:
            super.onDraw(r6)
            r6.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveSkewView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveSkewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
