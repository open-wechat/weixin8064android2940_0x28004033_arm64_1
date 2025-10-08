package e55;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public abstract class q extends View implements d0 {
    public boolean A;
    public final int B;
    public int C;
    public int D;
    public float E;
    public float F;
    public float G;
    public final int H;
    public final long[] I;

    /* renamed from: J */
    public final int[] f218853J;
    public int K;
    public int L;
    public final /* synthetic */ e0 M;

    /* renamed from: d */
    public Drawable f218854d;

    /* renamed from: e */
    public Drawable f218855e;

    /* renamed from: f */
    public Drawable f218856f;

    /* renamed from: g */
    public final PopupWindow f218857g;

    /* renamed from: h */
    public int f218858h;

    /* renamed from: i */
    public int f218859i;

    /* renamed from: m */
    public int f218860m;

    /* renamed from: n */
    public int f218861n;

    /* renamed from: o */
    public boolean f218862o;

    /* renamed from: p */
    public float f218863p;

    /* renamed from: q */
    public float f218864q;

    /* renamed from: r */
    public int f218865r;

    /* renamed from: s */
    public int f218866s;

    /* renamed from: t */
    public final float f218867t;

    /* renamed from: u */
    public final float f218868u;

    /* renamed from: v */
    public int f218869v;

    /* renamed from: w */
    public int f218870w;

    /* renamed from: x */
    public int f218871x;

    /* renamed from: y */
    public int f218872y;

    /* renamed from: z */
    public int f218873z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(e0 e0Var, Drawable drawable, Drawable drawable2, int i16, k kVar) {
        super(e0Var.U.getContext());
        this.M = e0Var;
        this.f218873z = -1;
        this.A = true;
        this.C = -1;
        this.D = -1;
        this.E = -1.0f;
        this.I = new long[5];
        this.f218853J = new int[5];
        this.K = 0;
        this.L = 0;
        lk.a(getContext(), 18);
        setId(i16);
        CustomTextView customTextView = e0Var.U;
        PopupWindow popupWindow = new PopupWindow(customTextView.getContext(), (AttributeSet) null, R.style.nb);
        this.f218857g = popupWindow;
        popupWindow.setSplitTouchEnabled(true);
        popupWindow.setClippingEnabled(false);
        androidx.core.widget.r.d(popupWindow, 1002);
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        popupWindow.setContentView(this);
        this.f218855e = drawable;
        this.f218856f = drawable2;
        p(true);
        this.B = customTextView.getContext().getResources().getDimensionPixelSize(R.dimen.abu);
        float preferredHeight = getPreferredHeight();
        float f16 = (-0.3f) * preferredHeight;
        this.f218867t = f16;
        float f17 = preferredHeight * 0.7f;
        this.f218868u = f17;
        this.H = (int) (f17 - f16);
    }

    private int getDrawHeight() {
        return this.f218854d.getIntrinsicHeight();
    }

    private int getDrawWidth() {
        return this.f218854d.getIntrinsicWidth();
    }

    private int getHorizontalOffset() {
        int preferredWidth = getPreferredWidth();
        int drawWidth = getDrawWidth();
        int i16 = this.f218866s;
        if (i16 != 3) {
            return i16 != 5 ? (preferredWidth - drawWidth) / 2 : preferredWidth - drawWidth;
        }
        return 0;
    }

    private q getOtherSelectionHandle() {
        b0 b0VarP = this.M.p();
        if (b0VarP == null || !b0VarP.a()) {
            return null;
        }
        a0 a0Var = b0VarP.f218700d;
        return a0Var != this ? a0Var : b0VarP.f218701e;
    }

    private void setVisible(boolean z16) {
        View contentView = this.f218857g.getContentView();
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/Editor$HandleView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/ui/widget/cedit/edit/Editor$HandleView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004b  */
    @Override // e55.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r4, int r5, boolean r6, boolean r7) {
        /*
            r3 = this;
            int r0 = r3.getCurrentCursorOffset()
            r1 = 0
            r3.n(r0, r7, r1)
            if (r6 != 0) goto Le
            boolean r6 = r3.A
            if (r6 == 0) goto L91
        Le:
            boolean r6 = r3.f218862o
            if (r6 == 0) goto L33
            int r6 = r3.f218869v
            if (r4 != r6) goto L1a
            int r7 = r3.f218870w
            if (r5 == r7) goto L30
        L1a:
            float r7 = r3.f218863p
            int r6 = r4 - r6
            float r6 = (float) r6
            float r7 = r7 + r6
            r3.f218863p = r7
            float r6 = r3.f218864q
            int r7 = r3.f218870w
            int r7 = r5 - r7
            float r7 = (float) r7
            float r6 = r6 + r7
            r3.f218864q = r6
            r3.f218869v = r4
            r3.f218870w = r5
        L30:
            r3.m()
        L33:
            boolean r6 = r3.f218862o
            r7 = 1
            e55.e0 r0 = r3.M
            if (r6 == 0) goto L3b
            goto L67
        L3b:
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r6 = r0.U
            e55.e0 r6 = r6.Z1
            if (r6 != 0) goto L42
            goto L4b
        L42:
            e55.s r2 = r6.f218751k
            if (r2 == 0) goto L4d
            int r6 = r2.f218886c
            if (r6 <= 0) goto L4b
            goto L4f
        L4b:
            r7 = r1
            goto L4f
        L4d:
            boolean r7 = r6.f218765y
        L4f:
            if (r7 == 0) goto L53
            r7 = r1
            goto L67
        L53:
            int r6 = r3.f218858h
            int r7 = r3.f218865r
            int r6 = r6 + r7
            int r7 = r3.getHorizontalOffset()
            int r6 = r6 + r7
            float r6 = (float) r6
            int r7 = r3.f218859i
            float r7 = (float) r7
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r2 = r0.U
            boolean r7 = r2.S(r6, r7)
        L67:
            if (r7 == 0) goto L86
            int r6 = r3.f218858h
            int r4 = r4 + r6
            int r6 = r3.f218859i
            int r5 = r5 + r6
            r3.f218860m = r4
            r3.f218861n = r5
            boolean r6 = r3.k()
            android.widget.PopupWindow r7 = r3.f218857g
            if (r6 == 0) goto L80
            r6 = -1
            r7.update(r4, r5, r6, r6)
            goto L8f
        L80:
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r6 = r0.U
            r7.showAtLocation(r6, r1, r4, r5)
            goto L8f
        L86:
            boolean r4 = r3.k()
            if (r4 == 0) goto L8f
            r3.b()
        L8f:
            r3.A = r1
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.q.a(int, int, boolean, boolean):void");
    }

    public void b() {
        this.f218862o = false;
        this.f218857g.dismiss();
        l();
    }

    public final void c() {
        e0 e0Var = this.M;
        y yVar = e0Var.f218746f;
        if (yVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                yVar.f218906a.dismiss();
            }
            yVar.f218907b.cancel();
            yVar.f218908c = false;
            e0Var.f218760t = false;
            n nVar = e0Var.f218761u;
            if (nVar != null) {
                nVar.f218841d = false;
                e0Var.x();
            }
            setVisible(true);
            q otherSelectionHandle = getOtherSelectionHandle();
            if (otherSelectionHandle != null) {
                otherSelectionHandle.setVisible(true);
            }
        }
    }

    public int d(Layout layout, int i16) {
        return (int) (e(layout, i16) - 0.5f);
    }

    public float e(Layout layout, int i16) {
        return layout.getPrimaryHorizontal(i16);
    }

    public abstract int f(boolean z16);

    public abstract int g(Drawable drawable, boolean z16);

    public abstract int getCurrentCursorOffset();

    public int getCursorOffset() {
        return 0;
    }

    public final int getIdealFingerToCursorOffset() {
        return this.H;
    }

    public float getIdealVerticalOffset() {
        return this.f218868u;
    }

    public abstract int getMagnifierHandleTrigger();

    public final int getPreferredHeight() {
        return Math.max(getDrawWidth(), this.B);
    }

    public final int getPreferredWidth() {
        return Math.max(getDrawWidth(), this.B);
    }

    public final boolean h(q qVar, Rect rect) {
        PopupWindow popupWindow = qVar.f218857g;
        int i16 = this.f218860m;
        return Rect.intersects(new Rect(i16, this.f218861n, popupWindow.getContentView().getWidth() + i16, this.f218861n + popupWindow.getContentView().getHeight()), rect);
    }

    public void i() {
        b();
        this.M.n().b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (k()) {
            n(getCurrentCursorOffset(), true, false);
        }
    }

    public boolean j(Layout layout, int i16) {
        return layout.isRtlCharAt(i16);
    }

    public boolean k() {
        return this.f218857g.isShowing();
    }

    public void l() {
    }

    public void m() {
    }

    public void n(int i16, boolean z16, boolean z17) {
        e0 e0Var = this.M;
        if (e0Var.U.getLayout() == null) {
            e0Var.z();
            return;
        }
        CustomTextView customTextView = e0Var.U;
        Layout layout = customTextView.getLayout();
        boolean z18 = i16 != this.f218873z;
        if (z18 || z16) {
            if (z18) {
                s(i16);
                int i17 = (this.K + 1) % 5;
                this.K = i17;
                this.f218853J[i17] = i16;
                this.I[i17] = SystemClock.uptimeMillis();
                this.L++;
            }
            int lineForOffset = layout.getLineForOffset(i16);
            this.C = lineForOffset;
            this.f218858h = ((d(layout, i16) - this.f218865r) - getHorizontalOffset()) + getCursorOffset();
            this.f218859i = layout.getLineBottom(lineForOffset);
            this.f218858h += customTextView.getCompoundPaddingLeft() - customTextView.getScrollX();
            this.f218859i += customTextView.x0();
            this.f218873z = i16;
            this.A = true;
        }
    }

    public void o() {
        if (k()) {
            return;
        }
        this.M.n().a(this, true);
        this.f218873z = -1;
        n(getCurrentCursorOffset(), false, false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int drawWidth = getDrawWidth();
        int drawHeight = getDrawHeight();
        int horizontalOffset = getHorizontalOffset();
        this.f218854d.setBounds(horizontalOffset, 0, drawWidth + horizontalOffset, drawHeight);
        this.f218854d.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(getPreferredWidth(), getPreferredHeight());
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, i16, i17)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.q.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p(boolean z16) {
        if (z16 || !this.f218862o) {
            e0 e0Var = this.M;
            Layout layout = e0Var.U.getLayout();
            if (layout == null) {
                return;
            }
            int currentCursorOffset = getCurrentCursorOffset();
            boolean zJ = j(layout, currentCursorOffset);
            Drawable drawable = this.f218854d;
            Drawable drawable2 = zJ ? this.f218856f : this.f218855e;
            this.f218854d = drawable2;
            this.f218865r = g(drawable2, zJ);
            this.f218866s = f(zJ);
            if (drawable == this.f218854d || !k()) {
                return;
            }
            int iD = ((d(layout, currentCursorOffset) - this.f218865r) - getHorizontalOffset()) + getCursorOffset();
            this.f218858h = iD;
            CustomTextView customTextView = e0Var.U;
            this.f218858h = iD + (customTextView.getCompoundPaddingLeft() - customTextView.getScrollX());
            this.A = true;
            a(this.f218869v, this.f218870w, false, false);
            postInvalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.q.q(android.view.MotionEvent):void");
    }

    public abstract void r(float f16, float f17, boolean z16);

    public abstract void s(int i16);

    public void setTargetWidth(int i16) {
    }
}
