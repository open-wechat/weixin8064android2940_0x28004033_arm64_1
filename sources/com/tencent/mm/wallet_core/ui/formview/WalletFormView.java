package com.tencent.mm.wallet_core.ui.formview;

import aa5.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;
import gf4.f;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nh5.a;
import r75.a0;
import v95.l;
import v95.u;
import z95.b0;
import z95.c0;
import z95.d0;
import z95.e0;
import z95.f0;
import z95.g0;
import z95.h0;
import z95.i0;
import z95.j0;
import z95.k0;
import z95.y;
import z95.z;

/* loaded from: classes10.dex */
public final class WalletFormView extends LinearLayout implements View.OnFocusChangeListener, a0 {
    public int A;
    public int B;
    public int C;
    public int D;
    public String E;
    public int F;
    public int G;
    public String H;
    public int I;

    /* renamed from: J */
    public int f200799J;
    public int K;
    public String L;
    public int M;
    public int N;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;

    /* renamed from: d */
    public k0 f200800d;

    /* renamed from: e */
    public j0 f200801e;

    /* renamed from: f */
    public TextView f200802f;

    /* renamed from: g */
    public TextView f200803g;

    /* renamed from: h */
    public TenpaySecureEditText f200804h;

    /* renamed from: i */
    public WalletIconImageView f200805i;

    /* renamed from: l1 */
    public int f200806l1;

    /* renamed from: m */
    public TextView f200807m;

    /* renamed from: n */
    public i0 f200808n;

    /* renamed from: o */
    public View.OnFocusChangeListener f200809o;

    /* renamed from: p */
    public View.OnClickListener f200810p;

    /* renamed from: p0 */
    public int f200811p0;

    /* renamed from: p1 */
    public int f200812p1;

    /* renamed from: q */
    public b f200813q;

    /* renamed from: r */
    public int f200814r;

    /* renamed from: s */
    public int f200815s;

    /* renamed from: t */
    public boolean f200816t;

    /* renamed from: u */
    public int f200817u;

    /* renamed from: v */
    public int f200818v;

    /* renamed from: w */
    public int f200819w;

    /* renamed from: x */
    public String f200820x;

    /* renamed from: x0 */
    public int f200821x0;

    /* renamed from: y */
    public int f200822y;

    /* renamed from: y0 */
    public int f200823y0;

    /* renamed from: z */
    public String f200824z;

    public WalletFormView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f200802f = null;
        this.f200803g = null;
        this.f200804h = null;
        this.f200805i = null;
        this.f200807m = null;
        this.f200808n = null;
        this.f200809o = null;
        this.f200810p = null;
        this.f200813q = null;
        this.f200814r = 0;
        this.f200815s = 0;
        this.f200816t = false;
        this.f200817u = -1;
        this.f200818v = -1;
        this.f200819w = 100;
        this.f200820x = "";
        this.f200822y = 0;
        this.f200824z = "";
        this.A = 8;
        this.B = -1;
        this.C = -1;
        this.D = 4;
        this.E = "";
        this.F = 8;
        this.H = "";
        this.I = -1;
        this.f200799J = 19;
        this.K = R.color.a0c;
        this.L = "";
        this.M = 0;
        this.N = Integer.MAX_VALUE;
        this.P = 1;
        this.Q = R.drawable.ap3;
        this.R = true;
        this.S = false;
        this.T = true;
        this.U = false;
        this.V = 1;
        this.W = 5;
        this.f200811p0 = R.color.vt;
        this.f200821x0 = 0;
        this.f200823y0 = 0;
        this.f200806l1 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178368g, i16, 0);
        this.f200817u = typedArrayObtainStyledAttributes.getResourceId(23, this.f200817u);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(30, 0);
        if (resourceId != 0) {
            this.f200820x = context.getString(resourceId);
        }
        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(32, -1);
        this.B = typedArrayObtainStyledAttributes.getResourceId(20, this.B);
        this.C = typedArrayObtainStyledAttributes.getColor(19, this.C);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(28, 0);
        if (resourceId2 != 0) {
            this.E = context.getString(resourceId2);
        }
        this.D = typedArrayObtainStyledAttributes.getInteger(21, this.D);
        this.f200822y = typedArrayObtainStyledAttributes.getInteger(31, this.f200822y);
        this.F = typedArrayObtainStyledAttributes.getInteger(29, this.F);
        this.A = typedArrayObtainStyledAttributes.getInteger(27, this.A);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(25, 0);
        if (resourceId3 != 0) {
            this.f200824z = context.getString(resourceId3);
        }
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(11, 0);
        if (resourceId4 != 0) {
            this.H = context.getString(resourceId4);
        }
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, -1);
        this.f200799J = typedArrayObtainStyledAttributes.getInteger(10, this.f200799J);
        this.K = typedArrayObtainStyledAttributes.getColor(17, this.K);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(16, 0);
        if (resourceId5 != 0) {
            this.L = context.getString(resourceId5);
        }
        this.M = typedArrayObtainStyledAttributes.getInt(9, this.M);
        this.N = typedArrayObtainStyledAttributes.getInteger(14, this.N);
        this.P = typedArrayObtainStyledAttributes.getInteger(15, this.P);
        this.Q = typedArrayObtainStyledAttributes.getResourceId(5, this.Q);
        this.R = typedArrayObtainStyledAttributes.getBoolean(7, this.R);
        this.S = typedArrayObtainStyledAttributes.getBoolean(6, this.S);
        this.T = typedArrayObtainStyledAttributes.getBoolean(7, this.T);
        this.V = typedArrayObtainStyledAttributes.getInteger(0, this.V);
        this.W = typedArrayObtainStyledAttributes.getInteger(1, this.W);
        this.f200819w = typedArrayObtainStyledAttributes.getInteger(18, this.f200819w);
        this.f200811p0 = typedArrayObtainStyledAttributes.getInteger(13, this.f200811p0);
        this.f200818v = typedArrayObtainStyledAttributes.getResourceId(24, this.f200818v);
        this.f200821x0 = typedArrayObtainStyledAttributes.getInteger(33, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(34, -1);
        this.f200823y0 = integer;
        if (this.f200821x0 == 1 && integer == -1) {
            this.f200823y0 = 4;
        }
        this.f200806l1 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        a.g(null, this.f200817u > 0);
        setOrientation(1);
        if (x8.K0(this.f200820x) || this.f200820x.length() <= 6) {
            View.inflate(context, this.f200817u, this);
        } else {
            View.inflate(context, this.f200818v, this);
        }
        this.f200802f = (TextView) findViewById(R.id.pf5);
        this.f200803g = (TextView) findViewById(R.id.pel);
        this.f200804h = (TenpaySecureEditText) findViewById(R.id.pbn);
        this.f200805i = (WalletIconImageView) findViewById(R.id.pcg);
        this.f200807m = (TextView) findViewById(R.id.pf4);
    }

    public static void a(WalletFormView walletFormView, Editable editable) {
        String strJ;
        boolean z16;
        j0 j0Var;
        int i16;
        int i17;
        int iIndexOf;
        walletFormView.getClass();
        String string = editable.toString();
        int iIndexOf2 = string.indexOf(".");
        int length = string.length();
        if (iIndexOf2 >= 0 && (iIndexOf = string.indexOf(".", iIndexOf2 + 1)) >= 0) {
            g(walletFormView.f200804h, string, iIndexOf, length);
            return;
        }
        int i18 = walletFormView.f200815s;
        if (i18 < 0 || iIndexOf2 < 0 || length - iIndexOf2 <= i18) {
            strJ = string;
            z16 = false;
        } else {
            strJ = j(string, i18 + iIndexOf2 + 1, length);
            z16 = true;
        }
        if (walletFormView.f200814r >= 0) {
            int selectionStart = walletFormView.f200804h.getSelectionStart();
            int i19 = walletFormView.f200814r;
            if (iIndexOf2 > i19) {
                boolean z17 = x8.f182599a;
                if (!(selectionStart == -1) && (i17 = iIndexOf2 - i19) > 0 && selectionStart - i17 >= 0) {
                    strJ = j(strJ, selectionStart - (iIndexOf2 - 7), selectionStart);
                    z16 = true;
                }
            } else {
                boolean z18 = x8.f182599a;
                if ((iIndexOf2 == -1) && length > i19 && selectionStart >= 0 && (i16 = selectionStart - (length - i19)) >= 0) {
                    strJ = j(strJ, i16, selectionStart);
                    z16 = true;
                }
            }
        }
        if (z16) {
            h(walletFormView.f200804h, string, strJ);
        }
        if ((z16 && !string.equals(strJ)) || (j0Var = walletFormView.f200801e) == null) {
            return;
        }
        WcPayKeyboard wcPayKeyboard = ((l) j0Var).f380505a;
        m2.j("MicroMsg.WcPayKeyBoard", "afterTextChanged code: %s text:%s", Integer.valueOf(wcPayKeyboard.K), string);
        u uVar = wcPayKeyboard.H;
        if (uVar != null) {
            int i26 = wcPayKeyboard.K;
            vm4.j jVar = ((f) uVar).f238059a;
            if (jVar != null) {
                jVar.b(i26, string);
            }
        }
        wcPayKeyboard.K = 0;
    }

    public static boolean f(String str, EditText editText) {
        if (str != null && editText != null) {
            int i16 = -1;
            for (int i17 = 0; i17 < str.length() && '0' == str.charAt(i17); i17++) {
                i16 = i17;
            }
            if (i16 == 0 && str.length() > 1) {
                int i18 = i16 + 1;
                if (str.charAt(i18) != '.') {
                    g(editText, str, 0, i18);
                    return true;
                }
            }
            if (i16 > 0) {
                int i19 = i16 + 1;
                if (str.length() == i19 || str.charAt(i19) == '.') {
                    g(editText, str, 0, i16);
                } else {
                    g(editText, str, 0, i19);
                }
                return true;
            }
        }
        return false;
    }

    public static void g(EditText editText, String str, int i16, int i17) {
        if (editText == null) {
            return;
        }
        h(editText, str, j(str, i16, i17));
    }

    public static void h(EditText editText, String str, String str2) {
        if (editText == null || x8.D0(str, str2)) {
            return;
        }
        if (x3.e()) {
            o(editText, str, str2);
        } else {
            x3.h(new d0(editText, str, str2));
        }
    }

    public static void i(EditText editText, String str, int i16, int i17) {
        if (editText == null) {
            return;
        }
        String strJ = j(str, i16, i17);
        if (x8.D0(str, strJ)) {
            return;
        }
        int selectionStart = editText.getSelectionStart();
        int selectionEnd = editText.getSelectionEnd();
        if (x8.K0(strJ)) {
            editText.setText("");
            return;
        }
        editText.setText(strJ);
        if (selectionStart > strJ.length()) {
            selectionStart = strJ.length();
        }
        if (selectionEnd > strJ.length()) {
            selectionEnd = strJ.length();
        }
        editText.setSelection(selectionStart, selectionEnd);
    }

    public static String j(String str, int i16, int i17) {
        if (str == null) {
            return "";
        }
        if (i16 >= str.length() || i16 < 0) {
            return str;
        }
        if (i17 >= str.length()) {
            return str.substring(0, i16);
        }
        String strSubstring = str.substring(0, i16);
        String strSubstring2 = str.substring(i17, str.length());
        boolean z16 = x8.f182599a;
        if (strSubstring == null) {
            strSubstring = "";
        }
        return strSubstring.concat(strSubstring2 != null ? strSubstring2 : "");
    }

    public static void o(EditText editText, String str, String str2) {
        int selectionStart = editText.getSelectionStart();
        int selectionEnd = editText.getSelectionEnd();
        if (x8.K0(str2)) {
            editText.setText("");
            return;
        }
        editText.setText(str2);
        if (selectionStart > str2.length()) {
            selectionStart = str2.length();
        }
        if (selectionEnd > str2.length()) {
            selectionEnd = str2.length();
        }
        editText.setSelection(selectionStart, selectionEnd);
    }

    public void b(TextWatcher textWatcher) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.addTextChangedListener(textWatcher);
        }
    }

    public boolean c(View view) {
        if (getVisibility() != 0) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            return true;
        }
        if (x8.K0(getText())) {
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = this.f200802f;
            if (textView != null) {
                textView.setEnabled(true);
            }
            return false;
        }
        if (n()) {
            if (view != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView2 = this.f200802f;
            if (textView2 != null) {
                textView2.setEnabled(true);
            }
            return true;
        }
        if (view != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/wallet_core/ui/formview/WalletFormView", "checkInputValid", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView3 = this.f200802f;
        if (textView3 != null) {
            textView3.setEnabled(false);
        }
        return false;
    }

    public void d() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.ClearInput();
        }
    }

    public void e() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.clearFocus();
        }
    }

    public EditText getContentEt() {
        return this.f200804h;
    }

    public int getEncrptType() {
        return this.f200819w;
    }

    public aa5.a getEventDelegate() {
        return null;
    }

    public String getHint() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        return tenpaySecureEditText != null ? tenpaySecureEditText.getHint().toString() : "";
    }

    public WalletIconImageView getInfoIv() {
        return this.f200805i;
    }

    public int getInputLength() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getInputLength();
        }
        return 0;
    }

    public i0 getInputValidChangeListener() {
        return this.f200808n;
    }

    public KeyListener getKeyListener() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getKeyListener();
        }
        m2.s("MicroMsg.WalletFormView", "hy: no content et", null);
        return null;
    }

    public b getLogicDelegate() {
        return this.f200813q;
    }

    public String getMD5Value() {
        String string = this.f200804h.getText().toString();
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        b bVar = this.f200813q;
        if (bVar != null && bVar.b()) {
            string = this.f200813q.e(this, string);
        }
        return z2.a(string);
    }

    public int getMaxInputLength() {
        return this.N;
    }

    public int getMinInputLength() {
        return this.P;
    }

    public TextView getPrefilledTv() {
        return this.f200803g;
    }

    public int getSelectionStart() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getSelectionStart();
        }
        return -1;
    }

    public String getText() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText == null) {
            m2.e("MicroMsg.WalletFormView", "hy: no content et. return nil", null);
            return "";
        }
        String strA = z.a(this.f200819w, tenpaySecureEditText, 0L, "", "");
        b bVar = this.f200813q;
        return (bVar == null || !bVar.b()) ? strA : this.f200813q.e(this, strA);
    }

    public TextView getTipsTv() {
        return this.f200807m;
    }

    public float getTitleMeasuredWidth() {
        return this.f200802f.getPaint().measureText(this.f200802f.getText(), 0, this.f200802f.getText().length());
    }

    public TextView getTitleTv() {
        return this.f200802f;
    }

    public int k(CharSequence charSequence, int i16, int i17) {
        if (this.f200812p1 == 0) {
            this.f200812p1 = (this.f200804h.getLeft() - this.f200802f.getLeft()) + this.f200804h.getPaddingLeft();
        }
        if (x8.D0(charSequence.toString(), "")) {
            return 0;
        }
        return (int) ((this.f200812p1 + ((i17 == 1 ? this.f200804h.getPaint().measureText("1") : this.f200804h.getPaint().measureText("2")) / 2.0f)) - (i16 / 2));
    }

    public final void l() {
        if (getTitleTv() != null) {
            getTitleTv().setText(this.f200820x);
            getTitleTv().setVisibility(this.f200822y);
            setTitleWidth(this.G);
        }
    }

    public boolean m(View view, MotionEvent motionEvent) {
        if (view != null && view.getVisibility() == 0) {
            Rect rect = new Rect();
            view.getHitRect(rect);
            if (view == this.f200805i) {
                rect.left -= 50;
                rect.right += 50;
                rect.top -= 25;
                rect.bottom += 25;
            }
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText == null) {
            m2.e("MicroMsg.WalletFormView", "hy: no content edit text. true as default", null);
            return true;
        }
        int inputLength = tenpaySecureEditText.getInputLength();
        if (inputLength > this.N || inputLength < this.P) {
            return false;
        }
        b bVar = this.f200813q;
        if (bVar != null) {
            return bVar.c(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        l();
        if (getPrefilledTv() != null) {
            getPrefilledTv().setText(this.f200824z);
            getPrefilledTv().setVisibility(this.A);
        }
        if (getInfoIv() != null) {
            getInfoIv().setImageResource(this.B);
            getInfoIv().setVisibility(this.D);
            if (this.C != -1) {
                getInfoIv().setmUserSetImageIconColor(this.C);
            }
        }
        if (getTipsTv() != null) {
            getTipsTv().setText(this.E);
            getTipsTv().setVisibility(this.F);
        }
        Context context = getContext();
        if (this.f200804h != null) {
            int i16 = this.f200823y0;
            if (i16 >= 0) {
                try {
                    this.f200804h.setTypeface(Typeface.createFromAsset(context.getAssets(), r1.G(i16)));
                } catch (Exception e16) {
                    m2.e("MicroMsg.WalletFormView", "setTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
            }
            if (this.I == -1) {
                this.f200804h.setHint(this.H);
            } else {
                SpannableString spannableString = new SpannableString(this.H + "  ");
                spannableString.setSpan(new mu4.a(this.I), 0, spannableString.length() + (-2), 33);
                spannableString.setSpan(new AbsoluteSizeSpan((int) this.f200804h.getTextSize(), false), spannableString.length() + (-2), spannableString.length(), 33);
                this.f200804h.setHint(new SpannedString(spannableString));
            }
            this.f200804h.setGravity(this.f200799J);
            this.f200804h.setTextColor(this.K);
            setText(this.L);
            y.a(this.f200804h, this.M, true);
            this.f200804h.setBackgroundResource(this.Q);
            this.f200804h.setEnabled(this.R);
            this.f200804h.setFocusable(this.T);
            this.f200804h.setClickable(this.S);
            this.f200804h.setHintTextColor(this.f200811p0);
            setImeOptions(this.W);
            setInputType(this.V);
            this.f200804h.addTextChangedListener(new z95.a0(this));
            this.f200804h.setOnFocusChangeListener(this);
            try {
                int i17 = this.f200806l1;
                boolean z16 = x8.f182599a;
                if (!(i17 == 0)) {
                    this.f200804h.setCursorStyle(i17);
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.WalletFormView", "set textCursorDrawable fail!!", null);
            }
        }
        s();
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            int i18 = this.V;
            if (i18 == 2) {
                tenpaySecureEditText.setKeyListener(new e0(this));
            } else if (i18 == 4) {
                tenpaySecureEditText.setKeyListener(new f0(this));
            } else if (i18 == 128) {
                tenpaySecureEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.f200804h.setKeyListener(new g0(this));
                this.f200804h.setRawInputType(18);
            } else if (i18 == 3) {
                tenpaySecureEditText.setKeyListener(new h0(this));
            } else {
                tenpaySecureEditText.setInputType(i18);
            }
            if (this.N != -1) {
                this.f200804h.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.N)});
            }
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f200809o;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        i0 i0Var = this.f200808n;
        if (i0Var != null) {
            i0Var.onInputValidChange(n());
        }
        if (n()) {
            TextView textView = this.f200802f;
            if (textView != null) {
                textView.setEnabled(true);
            }
        } else {
            TextView textView2 = this.f200802f;
            if (textView2 != null) {
                textView2.setEnabled(false);
            }
        }
        s();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null && m(tenpaySecureEditText, motionEvent) && !this.f200804h.isClickable()) {
            return true;
        }
        WalletIconImageView walletIconImageView = this.f200805i;
        if (walletIconImageView == null || !walletIconImageView.isClickable() || !m(this.f200805i, motionEvent) || motionEvent.getAction() != 1) {
            return false;
        }
        s();
        this.f200805i.performClick();
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public void p() {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setFocusable(true);
            this.f200804h.requestFocus();
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f200804h, 0);
        }
    }

    public void q(WalletBaseUI walletBaseUI) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setFocusable(true);
            this.f200804h.requestFocus();
            walletBaseUI.showTenpayKB();
        }
    }

    public void r(int i16, int i17) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            if (i16 >= 0 || i17 >= 0) {
                this.f200814r = i16;
                this.f200815s = i17;
                tenpaySecureEditText.addTextChangedListener(new c0(this));
            }
        }
    }

    public final void s() {
        TenpaySecureEditText tenpaySecureEditText;
        if (this.f200805i != null && !x8.K0(getText()) && (tenpaySecureEditText = this.f200804h) != null && tenpaySecureEditText.isEnabled() && this.f200804h.isClickable() && this.f200804h.isFocusable() && this.f200804h.isFocused()) {
            this.f200805i.setToClearState(new b0(this));
            return;
        }
        WalletIconImageView walletIconImageView = this.f200805i;
        if (walletIconImageView != null) {
            walletIconImageView.t();
        }
    }

    public void set3DesToView(String str) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.set3DesEncrptData(str);
        }
    }

    public void set3DesValStr(String str) {
        if (this.f200804h != null) {
            b bVar = this.f200813q;
            if (bVar == null || !bVar.a(this, str)) {
                this.f200804h.set3DesEncrptData(str);
                setSelection(getInputLength());
            }
        }
    }

    public void setBankcardTail(String str) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setBankcardTailNum(str);
        }
    }

    public void setContentClickable(boolean z16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setClickable(z16);
        }
    }

    public void setContentEnabled(boolean z16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setEnabled(z16);
        }
    }

    public void setContentFocusable(boolean z16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setFocusable(z16);
        }
    }

    public void setContentTextColor(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setTextColor(i16);
        }
    }

    public void setContentTextColorRes(int i16) {
        this.K = i16;
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setTextColor(getResources().getColor(this.K));
        }
    }

    public void setEncryptType(int i16) {
        this.f200819w = i16;
    }

    public void setEventDelegate(aa5.a aVar) {
    }

    public void setFilterChar(char[] cArr) {
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setFilters(inputFilterArr);
        }
    }

    public void setHint(CharSequence charSequence) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            if (this.I == -1) {
                tenpaySecureEditText.setHint(charSequence);
                return;
            }
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new AbsoluteSizeSpan(this.I, false), 0, spannableString.length(), 33);
            this.f200804h.setHint(new SpannedString(spannableString));
        }
    }

    public void setHintSize(int i16) {
        this.I = i16;
    }

    public void setImeOptions(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setImeOptions(i16);
        }
    }

    public void setInputEnable(boolean z16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setEnabled(z16);
        }
    }

    public void setInputType(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setInputType(i16);
        }
    }

    public void setIsSecretAnswer(boolean z16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setIsSecurityAnswerFormat(z16);
        }
    }

    public void setKeyListener(KeyListener keyListener) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setKeyListener(keyListener);
        }
    }

    public void setLogicDelegate(b bVar) {
        this.f200813q = bVar;
    }

    public void setMaxInputLength(int i16) {
        this.N = i16;
    }

    public void setMinInputLength(int i16) {
        this.P = i16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f200804h.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f200809o = onFocusChangeListener;
    }

    public void setOnInfoIvClickListener(View.OnClickListener onClickListener) {
        this.f200810p = onClickListener;
        if (getInfoIv() != null) {
            getInfoIv().setOnClickListener(this.f200810p);
        }
    }

    public void setOnInputValidChangeListener(i0 i0Var) {
        this.f200808n = i0Var;
    }

    public void setSelection(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setSelection(i16);
        }
    }

    public void setText(String str) {
        if (this.f200804h != null) {
            b bVar = this.f200813q;
            if (bVar == null || !bVar.d(this, str)) {
                this.f200804h.setText(str);
                this.f200804h.setSelection(getInputLength());
            }
        }
    }

    public void setTitleText(String str) {
        this.f200820x = str;
        l();
    }

    public void setTitleWidth(int i16) {
        ViewGroup.LayoutParams layoutParams;
        this.G = i16;
        if (i16 <= 0 || (layoutParams = this.f200802f.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = this.G;
        this.f200802f.setLayoutParams(layoutParams);
    }

    public void setWalletFormViewLimitListener(j0 j0Var) {
        this.f200801e = j0Var;
    }

    public void setmContentAbnormalMoneyCheck(boolean z16) {
        this.U = z16;
    }

    public void setmWalletFormViewListener(k0 k0Var) {
        this.f200800d = k0Var;
    }

    public WalletFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
