package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/CropOperationContainer;", "Landroid/widget/RelativeLayout;", "", "enable", "Loh5/f0;", "setEditorItemFirstTouch", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CropOperationContainer extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Set f166055d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f166056e;

    public CropOperationContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166055d = z.y0(new Integer[]{Integer.valueOf(R.id.oyw), Integer.valueOf(R.id.kv5)});
    }

    public final boolean a(MotionEvent motionEvent, boolean z16, View view) {
        int action = motionEvent.getAction();
        if (z16 || action == 3) {
            motionEvent.setAction(3);
            boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
            motionEvent.setAction(action);
            return zDispatchTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        o.f(motionEventObtain, "obtain(...)");
        motionEventObtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        boolean zDispatchTouchEvent2 = view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zDispatchTouchEvent2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            java.util.Objects.toString(r12)
            boolean r0 = r11.f166056e
            if (r0 != 0) goto Lc
            boolean r12 = super.dispatchTouchEvent(r12)
            return r12
        Lc:
            int r0 = r11.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L14:
            java.util.Set r4 = r11.f166055d
            r5 = -1
            if (r5 >= r0) goto L8e
            if (r3 == 0) goto L1d
            goto L8e
        L1d:
            android.view.View r5 = r11.getChildAt(r0)
            if (r5 == 0) goto L73
            if (r12 != 0) goto L26
            goto L73
        L26:
            float r6 = r12.getX()
            int r7 = r11.getScrollX()
            float r7 = (float) r7
            float r6 = r6 + r7
            int r7 = r5.getLeft()
            float r7 = (float) r7
            float r6 = r6 - r7
            float r7 = r12.getY()
            int r8 = r11.getScrollY()
            float r8 = (float) r8
            float r7 = r7 + r8
            int r8 = r5.getTop()
            float r8 = (float) r8
            float r7 = r7 - r8
            int r8 = r5.getVisibility()
            if (r8 != 0) goto L73
            r8 = 0
            int r9 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r9 < 0) goto L73
            int r9 = r5.getRight()
            int r10 = r5.getLeft()
            int r9 = r9 - r10
            float r9 = (float) r9
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 >= 0) goto L73
            int r6 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r6 < 0) goto L73
            int r6 = r5.getBottom()
            int r8 = r5.getTop()
            int r6 = r6 - r8
            float r6 = (float) r6
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 >= 0) goto L73
            r6 = r1
            goto L74
        L73:
            r6 = r2
        L74:
            if (r6 == 0) goto L8b
            int r6 = r5.getId()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r4 = r4.contains(r6)
            if (r4 == 0) goto L8b
            kotlin.jvm.internal.o.d(r12)
            boolean r3 = r11.a(r12, r2, r5)
        L8b:
            int r0 = r0 + (-1)
            goto L14
        L8e:
            int r0 = r11.getChildCount()
            int r0 = r0 - r1
        L93:
            if (r5 >= r0) goto Lbc
            if (r3 == 0) goto L98
            goto Lbc
        L98:
            android.view.View r1 = r11.getChildAt(r0)
            if (r1 == 0) goto Lb9
            if (r12 == 0) goto Lb9
            int r6 = r1.getVisibility()
            if (r6 != 0) goto Lb9
            int r6 = r1.getId()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r6 = r4.contains(r6)
            if (r6 != 0) goto Lb9
            boolean r1 = r11.a(r12, r2, r1)
            r3 = r1
        Lb9:
            int r0 = r0 + (-1)
            goto L93
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.widget.CropOperationContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setEditorItemFirstTouch(boolean z16) {
        this.f166056e = z16;
    }

    public CropOperationContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f166055d = z.y0(new Integer[]{Integer.valueOf(R.id.oyw), Integer.valueOf(R.id.kv5)});
    }
}
