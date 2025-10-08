package b43;

import android.content.Context;
import android.graphics.RectF;
import androidx.appcompat.widget.AppCompatButton;

/* loaded from: classes3.dex */
public final class d extends AppCompatButton {

    /* renamed from: f, reason: collision with root package name */
    public final int f11862f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11863g;

    /* renamed from: h, reason: collision with root package name */
    public float f11864h;

    /* renamed from: i, reason: collision with root package name */
    public float f11865i;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f11866m;

    /* renamed from: n, reason: collision with root package name */
    public RectF f11867n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, int i16) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f11862f = i16;
        setText("vConsole");
        setGravity(17);
        setBackground(new c(i16));
        setTextColor(-1);
        float f16 = getContext().getResources().getDisplayMetrics().density;
        int i17 = (int) (13 * f16);
        setPadding(i17, (int) (4 * f16), i17, (int) (6 * f16));
        this.f11866m = new int[2];
        this.f11867n = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() == null) {
            setBackground(new c(this.f11862f));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelPendingInputEvents();
        this.f11863g = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            kotlin.jvm.internal.o.d(r9)
            int r0 = r9.getAction()
            r1 = 1
            if (r0 == 0) goto L6e
            if (r0 == r1) goto L49
            r2 = 2
            if (r0 == r2) goto L11
            goto L92
        L11:
            boolean r0 = r8.f11863g
            if (r0 != 0) goto L25
            float r0 = r9.getRawX()
            float r2 = r9.getRawY()
            android.graphics.RectF r3 = r8.f11867n
            boolean r0 = r3.contains(r0, r2)
            if (r0 != 0) goto L92
        L25:
            float r0 = r8.getX()
            float r2 = r9.getRawX()
            float r3 = r8.f11864h
            float r2 = r2 - r3
            float r0 = r0 + r2
            r8.setX(r0)
            float r0 = r8.getY()
            float r2 = r9.getRawY()
            float r3 = r8.f11865i
            float r2 = r2 - r3
            float r0 = r0 + r2
            r8.setY(r0)
            r8.requestLayout()
            r8.f11863g = r1
            goto L92
        L49:
            boolean r0 = r8.f11863g
            if (r0 != 0) goto L61
            float r0 = r9.getRawX()
            float r2 = r9.getRawY()
            android.graphics.RectF r3 = r8.f11867n
            boolean r0 = r3.contains(r0, r2)
            if (r0 == 0) goto L61
            r8.performClick()
            goto L92
        L61:
            r9.getRawX()
            r9.getRawY()
            r9.getX()
            r9.getY()
            goto L92
        L6e:
            int[] r0 = r8.f11866m
            r8.getLocationOnScreen(r0)
            android.graphics.RectF r2 = new android.graphics.RectF
            r3 = 0
            r4 = r0[r3]
            float r4 = (float) r4
            r5 = r0[r1]
            float r5 = (float) r5
            int r6 = r8.getWidth()
            float r6 = (float) r6
            float r6 = r6 + r4
            r0 = r0[r1]
            float r0 = (float) r0
            int r7 = r8.getHeight()
            float r7 = (float) r7
            float r0 = r0 + r7
            r2.<init>(r4, r5, r6, r0)
            r8.f11867n = r2
            r8.f11863g = r3
        L92:
            float r0 = r9.getRawX()
            r8.f11864h = r0
            float r9 = r9.getRawY()
            r8.f11865i = r9
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b43.d.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
