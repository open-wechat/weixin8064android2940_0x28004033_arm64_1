package com.tencent.mm.mj_publisher.finder.shoot_composing.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lr0.a;
import lr0.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\n\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/widget/ShootComposingCameraViewContainer;", "Landroid/widget/FrameLayout;", "Llr0/b;", "d", "Llr0/b;", "getScaleMode", "()Llr0/b;", "setScaleMode", "(Llr0/b;)V", "scaleMode", "Llr0/a;", "e", "Llr0/a;", "getAspectRatio", "()Llr0/a;", "setAspectRatio", "(Llr0/a;)V", "aspectRatio", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ShootComposingCameraViewContainer extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public b scaleMode;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a aspectRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootComposingCameraViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.scaleMode = b.f299310d;
        this.aspectRatio = a.f299308d;
    }

    public final a getAspectRatio() {
        return this.aspectRatio;
    }

    public final b getScaleMode() {
        return this.scaleMode;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            int measuredWidth2 = childAt.getMeasuredWidth();
            int measuredHeight2 = childAt.getMeasuredHeight();
            int i27 = (measuredWidth - measuredWidth2) / 2;
            int i28 = (measuredHeight - measuredHeight2) / 2;
            childAt.layout(i27, i28, measuredWidth2 + i27, measuredHeight2 + i28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r9
  0x0037: PHI (r9v5 float) = (r9v3 float), (r9v7 float) binds: [B:18:0x0045, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r8 = r7.getMeasuredWidth()
            int r9 = r7.getMeasuredHeight()
            lr0.a r0 = r7.aspectRatio
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L21
            if (r0 != r1) goto L1b
            r0 = 1077936128(0x40400000, float:3.0)
            r2 = 1082130432(0x40800000, float:4.0)
            goto L25
        L1b:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L21:
            r0 = 1091567616(0x41100000, float:9.0)
            r2 = 1098907648(0x41800000, float:16.0)
        L25:
            lr0.b r3 = r7.scaleMode
            int r3 = r3.ordinal()
            if (r3 == 0) goto L3f
            if (r3 != r1) goto L39
            float r8 = (float) r8
            float r8 = r8 / r0
            float r9 = (float) r9
            float r9 = r9 / r2
            int r1 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r1 >= 0) goto L48
        L37:
            r8 = r9
            goto L48
        L39:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L3f:
            float r8 = (float) r8
            float r8 = r8 / r0
            float r9 = (float) r9
            float r9 = r9 / r2
            int r1 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r1 <= 0) goto L48
            goto L37
        L48:
            int r9 = r7.getChildCount()
            r1 = 0
        L4d:
            if (r1 >= r9) goto L69
            android.view.View r3 = r7.getChildAt(r1)
            float r4 = r0 * r8
            int r4 = (int) r4
            r5 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r5)
            float r6 = r2 * r8
            int r6 = (int) r6
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r5)
            r3.measure(r4, r5)
            int r1 = r1 + 1
            goto L4d
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.widget.ShootComposingCameraViewContainer.onMeasure(int, int):void");
    }

    public final void setAspectRatio(a aVar) {
        o.g(aVar, "<set-?>");
        this.aspectRatio = aVar;
    }

    public final void setScaleMode(b bVar) {
        o.g(bVar, "<set-?>");
        this.scaleMode = bVar;
    }
}
