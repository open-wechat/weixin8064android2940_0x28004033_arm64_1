package com.tencent.mm.wallet_core.keyboard;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.gridlayout.widget.GridLayout;
import bv4.n0;
import com.tencent.kinda.gen.TraitsType;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LayoutListenerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import de5.c;
import gf4.f;
import is4.a;
import iw1.c0;
import iw1.e0;
import oy1.e;
import v95.a0;
import v95.b;
import v95.d;
import v95.g;
import v95.h;
import v95.k;
import v95.l;
import v95.n;
import v95.o;
import v95.p;
import v95.q;
import v95.r;
import v95.s;
import v95.t;
import v95.u;
import v95.v;
import v95.w;
import vm4.j;

/* loaded from: classes10.dex */
public class WcPayKeyboard extends RelativeLayout {
    public static final /* synthetic */ int S = 0;
    public w A;
    public v B;
    public boolean C;
    public final boolean D;
    public Runnable E;
    public ObjectAnimator F;
    public ObjectAnimator G;
    public u H;
    public boolean I;

    /* renamed from: J */
    public WalletFormView f200445J;
    public int K;
    public String L;
    public c M;
    public InputConnection N;
    public final int P;
    public final int Q;
    public final int R;

    /* renamed from: d */
    public TextView f200446d;

    /* renamed from: e */
    public TextView f200447e;

    /* renamed from: f */
    public TextView f200448f;

    /* renamed from: g */
    public TextView f200449g;

    /* renamed from: h */
    public TextView f200450h;

    /* renamed from: i */
    public TextView f200451i;

    /* renamed from: m */
    public TextView f200452m;

    /* renamed from: n */
    public TextView f200453n;

    /* renamed from: o */
    public TextView f200454o;

    /* renamed from: p */
    public TextView f200455p;

    /* renamed from: q */
    public TextView f200456q;

    /* renamed from: r */
    public TextView f200457r;

    /* renamed from: s */
    public View f200458s;

    /* renamed from: t */
    public TextView f200459t;

    /* renamed from: u */
    public LinearLayout f200460u;

    /* renamed from: v */
    public ViewGroup f200461v;

    /* renamed from: w */
    public LinearLayout f200462w;

    /* renamed from: x */
    public WcPayKeyboardAnimationActionButton f200463x;

    /* renamed from: y */
    public EditText f200464y;

    /* renamed from: z */
    public View f200465z;

    public WcPayKeyboard(Context context) {
        super(context);
        this.A = w.INIT_STATE;
        this.C = false;
        this.D = true;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = false;
        this.f200445J = null;
        this.K = 0;
        this.L = "";
        this.M = null;
        this.N = null;
        this.P = 7;
        this.Q = 2;
        this.R = 7 + 2 + 2;
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0094 A[PHI: r10
  0x0094: PHI (r10v3 boolean) = (r10v2 boolean), (r10v2 boolean), (r10v4 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:112:0x0079, B:113:0x007b, B:117:0x0089, B:119:0x008c, B:120:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.wallet_core.keyboard.WcPayKeyboard r12, int r13) {
        /*
            android.view.inputmethod.InputConnection r0 = r12.N
            if (r0 != 0) goto L6
            goto L9a
        L6:
            java.lang.String r0 = r12.getInputConnectionText()
            android.view.inputmethod.InputConnection r1 = r12.N
            int r2 = r12.R
            r3 = 0
            java.lang.CharSequence r1 = r1.getTextBeforeCursor(r2, r3)
            if (r1 != 0) goto L17
            r1 = r3
            goto L1b
        L17:
            int r1 = r1.length()
        L1b:
            java.lang.String r2 = "."
            int r2 = r0.indexOf(r2)
            int r4 = r0.length()
            int r5 = r12.Q
            r6 = 56
            r7 = 7
            r8 = 1
            r9 = 67
            if (r13 == r9) goto L68
            r10 = 66
            if (r13 == r10) goto L68
            if (r13 == r6) goto L68
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r10 != 0) goto L68
            if (r2 < 0) goto L45
            if (r1 <= r2) goto L45
            int r10 = r4 - r2
            int r10 = r10 - r8
            if (r10 < r5) goto L50
            goto L4e
        L45:
            int r10 = r12.P
            if (r2 < 0) goto L4c
            if (r2 < r10) goto L50
            goto L4e
        L4c:
            if (r4 < r10) goto L50
        L4e:
            r10 = r3
            goto L51
        L50:
            r10 = r8
        L51:
            java.lang.String r11 = "0"
            boolean r11 = r0.startsWith(r11)
            if (r11 == 0) goto L69
            if (r1 != 0) goto L5e
            if (r13 != r7) goto L69
            goto L66
        L5e:
            if (r1 != r8) goto L69
            if (r13 != r7) goto L63
            goto L66
        L63:
            r12.m(r9, r13)
        L66:
            r10 = r3
            goto L69
        L68:
            r10 = r8
        L69:
            if (r13 != r6) goto L79
            if (r2 < 0) goto L6e
            goto L78
        L6e:
            int r6 = r4 - r1
            if (r6 <= r5) goto L73
            goto L78
        L73:
            if (r1 != 0) goto L79
            r12.m(r7, r13)
        L78:
            r10 = r3
        L79:
            if (r13 != r9) goto L94
            if (r2 < 0) goto L94
            if (r1 != r8) goto L83
            r12.m(r9, r7)
            r10 = r3
        L83:
            java.lang.String r2 = "0."
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L94
            r0 = 2
            if (r1 != r0) goto L94
            if (r4 <= r0) goto L94
            r12.m(r9, r9)
            goto L95
        L94:
            r3 = r10
        L95:
            if (r3 == 0) goto L9a
            r12.l(r13)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.keyboard.WcPayKeyboard.a(com.tencent.mm.wallet_core.keyboard.WcPayKeyboard, int):void");
    }

    public String getInputConnectionText() {
        InputConnection inputConnection = this.N;
        if (inputConnection == null) {
            return "";
        }
        int i16 = this.R;
        CharSequence textBeforeCursor = inputConnection.getTextBeforeCursor(i16, 0);
        CharSequence selectedText = this.N.getSelectedText(0);
        CharSequence textAfterCursor = this.N.getTextAfterCursor(i16, 0);
        return (textBeforeCursor == null ? "" : textBeforeCursor.toString()) + (selectedText == null ? "" : selectedText.toString()) + (textAfterCursor != null ? textAfterCursor.toString() : "");
    }

    public void setWindowViewBottomMargin(int i16) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f200465z.getLayoutParams();
        layoutParams.bottomMargin = i16;
        this.f200465z.setLayoutParams(layoutParams);
    }

    public void d(MMActivity mMActivity, int i16) {
        LayoutListenerView layoutListenerView = (LayoutListenerView) mMActivity.findViewById(R.id.jlt);
        layoutListenerView.setBackgroundColor(i16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        layoutListenerView.addView(this, layoutParams);
        setVisibility(8);
        this.f200465z = layoutListenerView.getChildAt(0);
        this.C = true;
    }

    public void e(boolean z16) {
        this.f200457r.setEnabled(z16);
        this.f200463x.setEnabled(z16);
        if (z16) {
            this.f200457r.setBackgroundResource(R.drawable.baf);
            this.f200457r.setTextColor(getResources().getColor(R.color.ab3));
        } else if (oj.C()) {
            this.f200457r.setBackgroundResource(R.drawable.bag);
            this.f200457r.setTextColor(Color.parseColor("#347051"));
        } else {
            this.f200457r.setBackgroundResource(R.drawable.baf);
            this.f200457r.setTextColor(Color.parseColor("#CDF2DF"));
        }
    }

    public final void f(boolean z16, boolean z17) {
        if (z16) {
            this.f200463x.setVisibility(0);
            WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = this.f200463x;
            if (wcPayKeyboardAnimationActionButton.f200486z) {
                int[] iArr = new int[2];
                this.f200457r.getLocationOnScreen(iArr);
                this.f200461v.getLocationOnScreen(new int[2]);
                if (this.f200459t.isShown()) {
                    this.f200459t.getHeight();
                    a.b(getContext(), 24);
                }
                this.f200458s.getHeight();
                a.b(getContext(), 16);
                this.f200463x.b(this.f200457r.getWidth(), this.f200457r.getHeight(), a.b(getContext(), 8), iArr[0]);
            } else {
                wcPayKeyboardAnimationActionButton.b(wcPayKeyboardAnimationActionButton.B, wcPayKeyboardAnimationActionButton.C, wcPayKeyboardAnimationActionButton.D, wcPayKeyboardAnimationActionButton.E);
            }
            this.f200463x.f200483w = ((Object) this.f200457r.getText()) + "";
            this.f200457r.setVisibility(4);
            x3.h(new s(this));
            return;
        }
        if (!z17) {
            WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton2 = this.f200463x;
            wcPayKeyboardAnimationActionButton2.f200475o = a.b(wcPayKeyboardAnimationActionButton2.f200467d, 4);
            wcPayKeyboardAnimationActionButton2.f200479s = wcPayKeyboardAnimationActionButton2.f200474n;
            wcPayKeyboardAnimationActionButton2.f200480t = wcPayKeyboardAnimationActionButton2.f200473m;
            wcPayKeyboardAnimationActionButton2.setTranslationX(wcPayKeyboardAnimationActionButton2.getTranslationX() + wcPayKeyboardAnimationActionButton2.f200476p);
            wcPayKeyboardAnimationActionButton2.invalidate();
            this.f200463x.setVisibility(8);
            return;
        }
        WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton3 = this.f200463x;
        if (wcPayKeyboardAnimationActionButton3.N == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(wcPayKeyboardAnimationActionButton3, "translationX", wcPayKeyboardAnimationActionButton3.f200484x, wcPayKeyboardAnimationActionButton3.f200485y);
            wcPayKeyboardAnimationActionButton3.N = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(wcPayKeyboardAnimationActionButton3.f200481u);
            wcPayKeyboardAnimationActionButton3.N.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        int i16 = wcPayKeyboardAnimationActionButton3.f200477q;
        wcPayKeyboardAnimationActionButton3.f200479s = i16;
        if (wcPayKeyboardAnimationActionButton3.P == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, wcPayKeyboardAnimationActionButton3.f200474n);
            wcPayKeyboardAnimationActionButton3.P = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(wcPayKeyboardAnimationActionButton3.f200482v);
            wcPayKeyboardAnimationActionButton3.P.addUpdateListener(new a0(wcPayKeyboardAnimationActionButton3));
        }
        wcPayKeyboardAnimationActionButton3.A = false;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) wcPayKeyboardAnimationActionButton3.getLayoutParams();
        layoutParams.height = wcPayKeyboardAnimationActionButton3.f200474n;
        wcPayKeyboardAnimationActionButton3.setLayoutParams(layoutParams);
        AnimatorSet animatorSet = new AnimatorSet();
        wcPayKeyboardAnimationActionButton3.Q = animatorSet;
        animatorSet.play(wcPayKeyboardAnimationActionButton3.P).with(wcPayKeyboardAnimationActionButton3.N);
        x3.h(new t(this));
    }

    public void g(boolean z16) {
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_pay_keyboard_num_enable_close, false);
        m2.j("MicroMsg.WcPayKeyBoard", "[isKeyboardNumberEnableClose] switch %s", Boolean.valueOf(zNa));
        if (!zNa || z16) {
            t(this.f200455p, z16);
            t(this.f200446d, z16);
            t(this.f200447e, z16);
            t(this.f200448f, z16);
            t(this.f200449g, z16);
            t(this.f200450h, z16);
            t(this.f200451i, z16);
            t(this.f200452m, z16);
            t(this.f200453n, z16);
            t(this.f200454o, z16);
            t(this.f200456q, z16);
            t(this.f200458s, z16);
        }
    }

    public String getEnterPayAmount() {
        j jVar;
        String str = this.L;
        this.L = "";
        c cVar = this.M;
        if (cVar != null) {
            cVar.cancel(false);
            this.M = null;
        }
        u uVar = this.H;
        if (uVar != null && (jVar = ((f) uVar).f238059a) != null) {
            jVar.b(0, "#callpay");
        }
        return str;
    }

    public EditText getInputEditText() {
        return this.f200464y;
    }

    public TextView getTipsTv() {
        return this.f200459t;
    }

    public void h() {
        this.f200459t.setVisibility(8);
        s();
    }

    public void i() {
        Boolean boolValueOf = Boolean.valueOf(isShown());
        w wVar = this.A;
        Boolean boolValueOf2 = Boolean.valueOf(n());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WcPayKeyBoard", "hideWcKb() %s %s %s [%s]", boolValueOf, wVar, boolValueOf2, new c4());
        g(false);
        if (n() || this.A == w.INIT_STATE || !isShown()) {
            return;
        }
        if (q()) {
            j(true);
        }
        if (r()) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.fd);
            animationLoadAnimation.setAnimationListener(new v95.c(this, true));
            this.f200463x.startAnimation(animationLoadAnimation);
        }
    }

    public final void j(boolean z16) throws Resources.NotFoundException {
        if (this.C) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.e1);
            animationLoadAnimation.setDuration(330L);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            animationLoadAnimation.setAnimationListener(new h(this, z16));
            this.f200462w.startAnimation(animationLoadAnimation);
            setWindowViewBottomMargin(0);
            return;
        }
        int height = this.f200462w.getHeight();
        if (this.G == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f200462w, "translationY", 0.0f, height);
            this.G = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(300L);
            this.G.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        this.G.removeAllListeners();
        this.G.addListener(new v95.a(this, height, z16));
        this.G.removeAllUpdateListeners();
        this.G.addUpdateListener(new b(this, height));
        this.G.start();
    }

    public final void k() {
        if (this.D) {
            LayoutInflater.from(getContext()).inflate(R.layout.d96, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.d98, (ViewGroup) this, true);
        }
        this.f200462w = (LinearLayout) findViewById(R.id.keyboard_base);
        this.f200455p = (TextView) findViewById(R.id.keyboard_0);
        this.f200446d = (TextView) findViewById(R.id.keyboard_1);
        this.f200447e = (TextView) findViewById(R.id.keyboard_2);
        this.f200448f = (TextView) findViewById(R.id.keyboard_3);
        this.f200449g = (TextView) findViewById(R.id.keyboard_4);
        this.f200450h = (TextView) findViewById(R.id.keyboard_5);
        this.f200451i = (TextView) findViewById(R.id.keyboard_6);
        this.f200452m = (TextView) findViewById(R.id.keyboard_7);
        this.f200453n = (TextView) findViewById(R.id.keyboard_8);
        this.f200454o = (TextView) findViewById(R.id.keyboard_9);
        this.f200456q = (TextView) findViewById(R.id.keyboard_dot);
        this.f200458s = findViewById(R.id.keyboard_del);
        TextView textView = (TextView) findViewById(R.id.keyboard_action);
        this.f200457r = textView;
        if (textView == null) {
            this.f200457r = new TextView(getContext());
        }
        WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = (WcPayKeyboardAnimationActionButton) findViewById(R.id.keyboard_animation_action);
        this.f200463x = wcPayKeyboardAnimationActionButton;
        if (wcPayKeyboardAnimationActionButton == null) {
            this.f200463x = new WcPayKeyboardAnimationActionButton(getContext());
        }
        this.f200459t = (TextView) findViewById(R.id.keyboard_tip_tv);
        this.f200460u = (LinearLayout) findViewById(R.id.keyboard_toolBar);
        this.f200461v = (ViewGroup) findViewById(R.id.keyboard_gl);
        this.f200457r.setTypeface(Typeface.defaultFromStyle(1));
        this.f200457r.setTextSize(1, a.q(getContext()) * 17.0f);
        k kVar = new k(this);
        this.f200462w.setOnClickListener(kVar);
        this.f200455p.setOnClickListener(kVar);
        this.f200446d.setOnClickListener(kVar);
        this.f200447e.setOnClickListener(kVar);
        this.f200448f.setOnClickListener(kVar);
        this.f200449g.setOnClickListener(kVar);
        this.f200450h.setOnClickListener(kVar);
        this.f200451i.setOnClickListener(kVar);
        this.f200452m.setOnClickListener(kVar);
        this.f200453n.setOnClickListener(kVar);
        this.f200454o.setOnClickListener(kVar);
        this.f200458s.setOnClickListener(kVar);
        this.f200456q.setOnClickListener(kVar);
        this.f200457r.setOnClickListener(kVar);
        this.f200463x.setOnClickListener(kVar);
        com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e();
        eVar.setViewType(TraitsType.BUTTON);
        this.f200457r.setAccessibilityDelegate(eVar);
        this.f200458s.setAccessibilityDelegate(eVar);
    }

    public final void l(int i16) {
        InputConnection inputConnection = this.N;
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, i16));
            this.N.sendKeyEvent(new KeyEvent(1, i16));
        }
    }

    public final void m(int i16, int i17) {
        if (this.N != null) {
            l(i16);
            postDelayed(new o(this, i17), 10L);
        }
    }

    public boolean n() {
        ObjectAnimator objectAnimator = this.G;
        boolean zIsRunning = objectAnimator == null ? false : objectAnimator.isRunning();
        ObjectAnimator objectAnimator2 = this.F;
        if (!(zIsRunning || (objectAnimator2 == null ? false : objectAnimator2.isRunning()))) {
            WcPayKeyboardAnimationActionButton wcPayKeyboardAnimationActionButton = this.f200463x;
            AnimatorSet animatorSet = wcPayKeyboardAnimationActionButton.M;
            if (!((animatorSet == null || wcPayKeyboardAnimationActionButton.L == null || wcPayKeyboardAnimationActionButton.K == null || wcPayKeyboardAnimationActionButton.f200466J == null) ? false : animatorSet.isRunning())) {
                return false;
            }
        }
        return true;
    }

    public boolean o() {
        return getVisibility() == 8 && !p();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (!isShown() || !q()) {
            return false;
        }
        v();
        return true;
    }

    public boolean p() {
        return this.A == w.INIT_STATE;
    }

    public boolean q() {
        return this.A == w.NORMAL_STATE;
    }

    public boolean r() {
        return this.A == w.SINGLE_ACTION_STATE;
    }

    public final void s() {
        if (this.f200462w.isShown()) {
            post(new r(this));
        }
    }

    public void setActionBtnColor(int i16) {
        this.f200457r.setBackgroundResource(i16);
        this.f200463x.setBackgroundResource(i16);
    }

    public void setActionText(String str) {
        this.f200457r.setText(str);
        this.f200463x.setContentDescription(str);
    }

    public void setHeightListener(v vVar) {
        this.B = vVar;
    }

    public void setInnerMode(boolean z16) {
        this.I = z16;
        if (z16 && this.f200445J == null) {
            WalletFormView walletFormView = (WalletFormView) findViewById(R.id.jq4);
            this.f200445J = walletFormView;
            this.f200464y = walletFormView.getContentEt();
            WalletFormView walletFormView2 = this.f200445J;
            if (walletFormView2.f200804h != null) {
                int i16 = this.P;
                int i17 = this.Q;
                if (i16 >= 0 || i17 >= 0) {
                    walletFormView2.f200814r = i16;
                    walletFormView2.f200815s = i17;
                    walletFormView2.f200816t = true;
                }
            }
            walletFormView2.setmContentAbnormalMoneyCheck(true);
            this.f200445J.setWalletFormViewLimitListener(new l(this));
            this.f200445J.setOnEditorActionListener(new n(this));
        }
    }

    public void setInputConnection(InputConnection inputConnection) {
        m2.j("MicroMsg.WcPayKeyBoard", "setInputConnection", null);
        this.N = inputConnection;
    }

    public void setInputEditText(EditText editText) {
        if (editText != null) {
            this.f200464y = editText;
            this.I = false;
            this.f200445J = null;
        }
    }

    public void setIsOnlySupportInteger(boolean z16) {
        if (z16) {
            this.f200456q.setVisibility(8);
            GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) this.f200455p.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.f7227b = GridLayout.l(0, 3, GridLayout.f7213w, 1.0f);
                this.f200455p.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f200456q.setVisibility(0);
        GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) this.f200455p.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.f7227b = GridLayout.l(0, 2, GridLayout.f7213w, 1.0f);
            this.f200455p.setLayoutParams(layoutParams2);
        }
    }

    public void setTipText(String str) {
        this.f200459t.setText(str);
        this.f200459t.setVisibility(0);
        s();
    }

    public void setToolBarContent(View view) {
        if (view == null) {
            return;
        }
        this.f200460u.setVisibility(0);
        this.f200460u.removeAllViews();
        this.f200459t.setVisibility(8);
        this.f200460u.addView(view, -1, -2);
        s();
    }

    public final void t(View view, boolean z16) {
        if (view != null) {
            view.setEnabled(z16);
        }
    }

    public void u() {
        Boolean boolValueOf = Boolean.valueOf(isShown());
        w wVar = this.A;
        Boolean boolValueOf2 = Boolean.valueOf(n());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WcPayKeyBoard", " showNormalStWcKb() %s %s %s [%s]", boolValueOf, wVar, boolValueOf2, new c4());
        g(true);
        if (n()) {
            if (this.I) {
                this.E = new q(this);
                return;
            }
            return;
        }
        if (!isShown()) {
            if (r()) {
                f(false, false);
            }
            g(true);
            setVisibility(0);
            this.f200462w.setVisibility(4);
            this.f200462w.post(new g(this, true));
        } else if (r()) {
            f(false, true);
        }
        this.A = w.NORMAL_STATE;
    }

    public void v() {
        Boolean boolValueOf = Boolean.valueOf(isShown());
        w wVar = this.A;
        Boolean boolValueOf2 = Boolean.valueOf(n());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WcPayKeyBoard", "showSingleActionStWcKb() %s %s %s [%s]", boolValueOf, wVar, boolValueOf2, new c4());
        g(true);
        if (n()) {
            if (this.I) {
                this.E = new p(this);
                return;
            }
            return;
        }
        if (this.A == w.INIT_STATE) {
            return;
        }
        if (isShown() && q()) {
            f(true, false);
        } else if (!isShown()) {
            if (q()) {
                m2.e("MicroMsg.WcPayKeyBoard", "showSingleActionStWcKb() why here??", null);
            } else if (r()) {
                setVisibility(0);
                this.f200463x.setVisibility(0);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.fc);
                animationLoadAnimation.setAnimationListener(new d(this));
                this.f200463x.startAnimation(animationLoadAnimation);
            }
        }
        this.A = w.SINGLE_ACTION_STATE;
    }

    public WcPayKeyboard(Context context, boolean z16) {
        super(context);
        this.A = w.INIT_STATE;
        this.C = false;
        this.D = true;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = false;
        this.f200445J = null;
        this.K = 0;
        this.L = "";
        this.M = null;
        this.N = null;
        this.P = 7;
        this.Q = 2;
        this.R = 7 + 2 + 2;
        this.D = z16;
        k();
    }

    public WcPayKeyboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = w.INIT_STATE;
        this.C = false;
        this.D = true;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = false;
        this.f200445J = null;
        this.K = 0;
        this.L = "";
        this.M = null;
        this.N = null;
        this.P = 7;
        this.Q = 2;
        this.R = 7 + 2 + 2;
        k();
    }

    public WcPayKeyboard(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.A = w.INIT_STATE;
        this.C = false;
        this.D = true;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = false;
        this.f200445J = null;
        this.K = 0;
        this.L = "";
        this.M = null;
        this.N = null;
        this.P = 7;
        this.Q = 2;
        this.R = 7 + 2 + 2;
        k();
    }
}
