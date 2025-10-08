package e55;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.view.ActionMode;
import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public final class a0 extends q {
    public final int N;
    public boolean P;
    public float Q;
    public float R;
    public boolean S;
    public final float T;
    public final int[] U;
    public final /* synthetic */ e0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(e0 e0Var, Drawable drawable, Drawable drawable2, int i16, int i17) {
        super(e0Var, drawable, drawable2, i16, null);
        this.V = e0Var;
        this.P = false;
        this.S = false;
        this.U = new int[2];
        this.N = i17;
        this.T = ViewConfiguration.get(e0Var.U.getContext()).getScaledTouchSlop() * 4;
    }

    @Override // e55.q
    public float e(Layout layout, int i16) {
        return t(layout, i16, u());
    }

    @Override // e55.q
    public int f(boolean z16) {
        return z16 == u() ? 3 : 5;
    }

    @Override // e55.q
    public int g(Drawable drawable, boolean z16) {
        return z16 == u() ? drawable.getIntrinsicWidth() / 4 : (drawable.getIntrinsicWidth() * 3) / 4;
    }

    @Override // e55.q
    public int getCurrentCursorOffset() {
        boolean zU = u();
        e0 e0Var = this.V;
        return zU ? e0Var.U.getSelectionStart() : e0Var.U.getSelectionEnd();
    }

    @Override // e55.q
    public int getMagnifierHandleTrigger() {
        return u() ? 1 : 2;
    }

    @Override // e55.q
    public boolean j(Layout layout, int i16) {
        if (!u()) {
            i16 = Math.max(i16 - 1, 0);
        }
        return layout.isRtlCharAt(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // e55.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r1, boolean r2, boolean r3) {
        /*
            r0 = this;
            super.n(r1, r2, r3)
            r2 = -1
            if (r1 == r2) goto L19
            e55.e0 r2 = r0.V
            i55.b r2 = r2.q()
            r2.a(r1)
            java.text.BreakIterator r2 = r2.f267141d
            boolean r1 = r2.isBoundary(r1)
            if (r1 != 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            r0.P = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.a0.n(int, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    @Override // e55.q, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            e55.e0 r0 = r3.V
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r0 = r0.U
            r1 = 1
            boolean r0 = r0.P(r4, r1)
            if (r0 != 0) goto Lc
            return r1
        Lc:
            super.onTouchEvent(r4)
            int r0 = r4.getActionMasked()
            if (r0 == 0) goto L26
            if (r0 == r1) goto L22
            r2 = 2
            if (r0 == r2) goto L1e
            r4 = 3
            if (r0 == r4) goto L22
            goto L30
        L1e:
            r3.q(r4)
            goto L30
        L22:
            r3.c()
            goto L30
        L26:
            r0 = 0
            r3.Q = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.R = r0
            r3.q(r4)
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.a0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0102 A[PHI: r15
  0x0102: PHI (r15v10 boolean) = (r15v9 boolean), (r15v13 boolean) binds: [B:60:0x0100, B:57:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104 A[PHI: r15
  0x0104: PHI (r15v12 boolean) = (r15v9 boolean), (r15v13 boolean) binds: [B:60:0x0100, B:57:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0124  */
    @Override // e55.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(float r18, float r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.a0.r(float, float, boolean):void");
    }

    @Override // e55.q
    public void s(int i16) {
        boolean zU = u();
        e0 e0Var = this.V;
        if (zU) {
            Selection.setSelection((Spannable) e0Var.U.getText(), i16, e0Var.U.getSelectionEnd());
        } else {
            Selection.setSelection((Spannable) e0Var.U.getText(), e0Var.U.getSelectionStart(), i16);
        }
        p(false);
        ActionMode actionMode = e0Var.f218743c;
        if (actionMode == null || actionMode == null) {
            return;
        }
        actionMode.invalidate();
    }

    public final float t(Layout layout, int i16, boolean z16) {
        return layout.isRtlCharAt(z16 ? i16 : Math.max(i16 + (-1), 0)) == (layout.getParagraphDirection(layout.getLineForOffset(i16)) == -1) ? layout.getPrimaryHorizontal(i16) : layout.getSecondaryHorizontal(i16);
    }

    public final boolean u() {
        return this.N == 0;
    }

    public final void v(int i16, boolean z16) {
        boolean zU = u();
        e0 e0Var = this.V;
        int selectionEnd = zU ? e0Var.U.getSelectionEnd() : e0Var.U.getSelectionStart();
        if ((u() && i16 >= selectionEnd) || (!u() && i16 <= selectionEnd)) {
            this.Q = 0.0f;
            Layout layout = e0Var.U.getLayout();
            if (layout != null && i16 != selectionEnd) {
                float fT = t(layout, i16, u());
                float fT2 = t(layout, selectionEnd, !u());
                float fT3 = t(layout, this.f218873z, u());
                if ((fT3 < fT2 && fT < fT2) || (fT3 > fT2 && fT > fT2)) {
                    int currentCursorOffset = getCurrentCursorOffset();
                    if (!u()) {
                        Math.max(currentCursorOffset - 1, 0);
                    }
                    n(u() ? (int) 0 : h55.b.c(0L), false, z16);
                    return;
                }
            }
            i16 = e0Var.l(selectionEnd, !u());
        }
        n(i16, false, z16);
    }
}
