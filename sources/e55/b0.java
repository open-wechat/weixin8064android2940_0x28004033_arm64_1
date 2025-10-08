package e55;

import android.text.Selection;
import android.text.Spannable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class b0 implements p {

    /* renamed from: d */
    public a0 f218700d;

    /* renamed from: e */
    public a0 f218701e;

    /* renamed from: f */
    public int f218702f;

    /* renamed from: g */
    public int f218703g;

    /* renamed from: h */
    public boolean f218704h;

    /* renamed from: m */
    public boolean f218706m;

    /* renamed from: q */
    public final /* synthetic */ e0 f218710q;

    /* renamed from: i */
    public int f218705i = -1;

    /* renamed from: n */
    public int f218707n = -1;

    /* renamed from: o */
    public boolean f218708o = false;

    /* renamed from: p */
    public int f218709p = 0;

    public b0(e0 e0Var) {
        this.f218710q = e0Var;
        g();
    }

    @Override // e55.p
    public boolean a() {
        a0 a0Var = this.f218700d;
        return a0Var != null && a0Var.k();
    }

    public void b(int i16) {
        show();
        this.f218709p = i16;
        e0 e0Var = this.f218710q;
        CustomTextView customTextView = e0Var.U;
        f0 f0Var = e0Var.O;
        this.f218705i = customTextView.J(f0Var.f218769a, f0Var.f218770b);
        this.f218707n = e0Var.U.I(e0Var.O.f218770b);
        c();
        e0Var.U.getParent().requestDisallowInterceptTouchEvent(true);
        e0Var.U.cancelLongPress();
    }

    public void c() {
        a0 a0Var = this.f218700d;
        if (a0Var != null) {
            a0Var.i();
        }
        a0 a0Var2 = this.f218701e;
        if (a0Var2 != null) {
            a0Var2.i();
        }
    }

    public final void d() {
        if (this.f218700d == null) {
            e0 e0Var = this.f218710q;
            this.f218700d = new a0(e0Var, e0Var.G, e0Var.H, R.id.mkq, 0);
        }
        if (this.f218701e == null) {
            e0 e0Var2 = this.f218710q;
            this.f218701e = new a0(e0Var2, e0Var2.H, e0Var2.G, R.id.mkp, 1);
        }
        this.f218700d.o();
        this.f218701e.o();
        this.f218710q.r();
    }

    @Override // e55.p
    public boolean e() {
        if (this.f218709p != 0) {
            return true;
        }
        a0 a0Var = this.f218700d;
        if (a0Var != null && a0Var.f218862o) {
            return true;
        }
        a0 a0Var2 = this.f218701e;
        return a0Var2 != null && a0Var2.f218862o;
    }

    public final void f() {
        this.f218705i = -1;
        this.f218709p = 0;
        this.f218708o = false;
        e0 e0Var = this.f218710q;
        int selectionStart = e0Var.U.getSelectionStart();
        int selectionEnd = e0Var.U.getSelectionEnd();
        if (selectionStart < 0 || selectionEnd < 0) {
            Selection.removeSelection((Spannable) e0Var.U.getText());
        } else if (selectionStart > selectionEnd) {
            Selection.setSelection((Spannable) e0Var.U.getText(), selectionEnd, selectionStart);
        }
    }

    public void g() {
        this.f218703g = -1;
        this.f218702f = -1;
        f();
    }

    public final void h(MotionEvent motionEvent) {
        int i16;
        int iB;
        int iB2;
        e0 e0Var = this.f218710q;
        if (e0Var.U.getLayout() != null) {
            int i17 = this.f218709p;
            CustomTextView customTextView = e0Var.U;
            if (i17 == 1) {
                i(this.f218705i, customTextView.J(motionEvent.getX(), motionEvent.getY()), motionEvent.isFromSource(4098));
                return;
            }
            if (i17 != 2) {
                if (i17 != 3) {
                    return;
                }
                int iJ = customTextView.J(motionEvent.getX(), motionEvent.getY());
                long jM = e0Var.m(Math.min(iJ, this.f218705i), Math.max(iJ, this.f218705i));
                i((int) (jM >>> 32), h55.b.c(jM), motionEvent.isFromSource(4098));
                return;
            }
            if (this.f218706m) {
                return;
            }
            boolean zIsFromSource = motionEvent.isFromSource(8194);
            ViewConfiguration viewConfiguration = ViewConfiguration.get(customTextView.getContext());
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            if (zIsFromSource) {
                i16 = customTextView.I(y16);
            } else {
                if (this.f218708o) {
                    int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
                    a0 a0Var = this.f218700d;
                    y16 -= a0Var != null ? a0Var.getIdealVerticalOffset() : scaledTouchSlop;
                }
                i16 = e0Var.i(customTextView.getLayout(), this.f218707n, y16);
                if (!this.f218708o && i16 != this.f218707n) {
                    this.f218708o = true;
                    return;
                }
            }
            int offsetForHorizontal = customTextView.getLayout().getOffsetForHorizontal(i16, customTextView.B(x16));
            if (this.f218705i < offsetForHorizontal) {
                iB = e0.a(e0Var, offsetForHorizontal);
                iB2 = e0.b(e0Var, this.f218705i);
            } else {
                iB = e0.b(e0Var, offsetForHorizontal);
                int iA = e0.a(e0Var, this.f218705i);
                if (iA == iB) {
                    iB = e0Var.l(iB, false);
                }
                iB2 = iA;
            }
            this.f218707n = i16;
            i(iB2, iB, motionEvent.isFromSource(4098));
        }
    }

    public final void i(int i16, int i17, boolean z16) {
        e0 e0Var = this.f218710q;
        if (z16) {
            e0Var.getClass();
        }
        Selection.setSelection((Spannable) e0Var.U.getText(), i16, i17);
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public void onTouchModeChanged(boolean z16) {
        if (z16) {
            return;
        }
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0014  */
    @Override // e55.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            r4 = this;
            e55.e0 r0 = r4.f218710q
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r1 = r0.U
            e55.e0 r1 = r1.Z1
            r2 = 0
            if (r1 != 0) goto La
            goto L14
        La:
            e55.s r3 = r1.f218751k
            if (r3 == 0) goto L16
            int r1 = r3.f218886c
            if (r1 <= 0) goto L14
            r1 = 1
            goto L18
        L14:
            r1 = r2
            goto L18
        L16:
            boolean r1 = r1.f218765y
        L18:
            if (r1 == 0) goto L1b
            return
        L1b:
            r0.w(r2)
            r4.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.b0.show():void");
    }
}
