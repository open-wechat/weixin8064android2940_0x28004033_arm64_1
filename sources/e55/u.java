package e55;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class u extends q {
    public float N;
    public float P;
    public Runnable Q;
    public boolean R;
    public final int S;
    public final /* synthetic */ e0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(e0 e0Var, Drawable drawable) {
        super(e0Var, drawable, drawable, R.id.hdx, null);
        this.T = e0Var;
        this.R = false;
        this.S = 255;
    }

    @Override // e55.q
    public void b() {
        super.b();
        this.R = false;
    }

    @Override // e55.q
    public int d(Layout layout, int i16) {
        e0 e0Var = this.T;
        if (e0Var.F == null) {
            return super.d(layout, i16);
        }
        return e0Var.c(e0Var.F, layout.getPrimaryHorizontal(i16)) + e0Var.T.left;
    }

    @Override // e55.q
    public int f(boolean z16) {
        return 1;
    }

    @Override // e55.q
    public int g(Drawable drawable, boolean z16) {
        return drawable.getIntrinsicWidth() / 2;
    }

    @Override // e55.q
    public int getCurrentCursorOffset() {
        return this.T.U.getSelectionStart();
    }

    @Override // e55.q
    public int getCursorOffset() {
        int cursorOffset = super.getCursorOffset();
        e0 e0Var = this.T;
        Drawable drawable = e0Var.F;
        if (drawable == null) {
            return cursorOffset;
        }
        drawable.getPadding(e0Var.T);
        int intrinsicWidth = e0Var.F.getIntrinsicWidth();
        Rect rect = e0Var.T;
        return cursorOffset + (((intrinsicWidth - rect.left) - rect.right) / 2);
    }

    @Override // e55.q
    public int getMagnifierHandleTrigger() {
        return 0;
    }

    @Override // e55.q
    public boolean k() {
        if (this.R) {
            return false;
        }
        return super.k();
    }

    @Override // e55.q
    public void l() {
        Runnable runnable = this.Q;
        if (runnable != null) {
            this.T.U.removeCallbacks(runnable);
        }
    }

    @Override // e55.q
    public void m() {
        Runnable runnable = this.Q;
        if (runnable != null) {
            this.T.U.removeCallbacks(runnable);
        }
    }

    @Override // e55.q
    public void o() {
        super.o();
        this.R = false;
        this.f218854d.setAlpha(this.S);
    }

    @Override // e55.q, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // e55.q, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e0 e0Var = this.T;
        if (!e0Var.U.P(motionEvent, true)) {
            return true;
        }
        super.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.L > 1) {
                    ActionMode actionMode = e0Var.f218743c;
                    if (actionMode != null) {
                        actionMode.invalidateContentRect();
                    }
                } else {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(e0Var.U.getContext());
                    float f16 = this.N;
                    float f17 = this.P;
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                    float f18 = rawX - f16;
                    float f19 = rawY - f17;
                    if ((f18 * f18) + (f19 * f19) <= ((float) (scaledTouchSlop * scaledTouchSlop))) {
                        if (e0Var.t()) {
                            e0Var.H();
                        } else {
                            e0Var.J();
                        }
                    }
                }
            } else if (actionMasked == 2) {
                q(motionEvent);
            } else if (actionMasked == 3) {
            }
            t();
            c();
        } else {
            this.N = motionEvent.getRawX();
            this.P = motionEvent.getRawY();
            q(motionEvent);
        }
        return true;
    }

    @Override // e55.q
    public void p(boolean z16) {
        super.p(z16);
        this.f218854d.setAlpha(this.S);
    }

    @Override // e55.q
    public void r(float f16, float f17, boolean z16) {
        e0 e0Var = this.T;
        Layout layout = e0Var.U.getLayout();
        int offsetForHorizontal = -1;
        if (layout != null) {
            if (this.D == -1) {
                this.D = e0Var.U.I(f17);
            }
            int i16 = e0Var.i(layout, this.D, f17);
            CustomTextView customTextView = this.M.U;
            offsetForHorizontal = customTextView.getLayout().getOffsetForHorizontal(i16, customTextView.B(f16));
            this.D = i16;
        }
        n(offsetForHorizontal, false, z16);
        ActionMode actionMode = e0Var.f218743c;
        if (actionMode == null || actionMode == null) {
            return;
        }
        actionMode.invalidate();
    }

    @Override // e55.q
    public void s(int i16) {
        Selection.setSelection((Spannable) this.T.U.getText(), i16);
    }

    public final void t() {
        Runnable runnable = this.Q;
        e0 e0Var = this.T;
        if (runnable == null) {
            this.Q = new t(this);
        } else if (runnable != null) {
            e0Var.U.removeCallbacks(runnable);
        }
        e0Var.U.postDelayed(this.Q, 4000L);
    }
}
