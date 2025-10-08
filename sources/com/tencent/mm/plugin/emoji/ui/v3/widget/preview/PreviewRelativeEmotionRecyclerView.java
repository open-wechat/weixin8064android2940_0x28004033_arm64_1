package com.tencent.mm.plugin.emoji.ui.v3.widget.preview;

import a75.b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pu1.a;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/widget/preview/PreviewRelativeEmotionRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewRelativeEmotionRecyclerView extends RecyclerView {
    public final b U1;
    public boolean V1;
    public boolean W1;
    public float X1;
    public float Y1;
    public final int Z1;

    /* renamed from: a2, reason: collision with root package name */
    public final long f92999a2;

    /* renamed from: b2, reason: collision with root package name */
    public final boolean f93000b2;

    /* renamed from: c2, reason: collision with root package name */
    public final Runnable f93001c2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewRelativeEmotionRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r7, r0)
            boolean r0 = r6.f93000b2
            if (r0 != 0) goto Le
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        Le:
            int r1 = r7.getActionMasked()
            java.lang.Runnable r2 = r6.f93001c2
            r3 = 3
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L5b
            if (r1 == r5) goto L56
            r0 = 2
            if (r1 == r0) goto L21
            if (r1 == r3) goto L56
            goto L78
        L21:
            r7.getX()
            r7.getY()
            boolean r0 = r6.V1
            if (r0 == 0) goto L78
            boolean r0 = r6.W1
            if (r0 != 0) goto L78
            float r0 = r6.X1
            float r1 = r7.getX()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r6.Z1
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L50
            float r0 = r6.Y1
            float r4 = r7.getY()
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L78
        L50:
            r6.W1 = r5
            r6.removeCallbacks(r2)
            goto L78
        L56:
            r6.V1 = r4
            r6.W1 = r4
            goto L78
        L5b:
            r6.V1 = r5
            r6.W1 = r4
            float r1 = r7.getX()
            r6.X1 = r1
            float r1 = r7.getY()
            r6.Y1 = r1
            r7.getX()
            r7.getY()
            if (r0 == 0) goto L78
            long r0 = r6.f92999a2
            r6.postDelayed(r2, r0)
        L78:
            int r0 = r7.getActionMasked()
            if (r0 == r3) goto L84
            int r0 = r7.getActionMasked()
            if (r0 != r5) goto L8e
        L84:
            r6.removeCallbacks(r2)
            a75.b r0 = r6.U1
            if (r0 == 0) goto L8e
            r0.c()
        L8e:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.v3.widget.preview.PreviewRelativeEmotionRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        return super.onInterceptTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewRelativeEmotionRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93000b2 = true;
        this.f93001c2 = new a(this);
        this.U1 = new a75.o(context, -1);
        this.f92999a2 = ViewConfiguration.getLongPressTimeout();
        this.Z1 = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
