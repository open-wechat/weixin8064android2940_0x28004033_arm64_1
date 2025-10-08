package com.tencent.mm.plugin.recharge.ui.form;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.telephony.PhoneNumberUtils;
import android.text.InputFilter;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import jh3.b;
import jh3.c;
import jh3.k;
import jh3.l;
import jh3.m;
import jh3.n;
import jh3.o;
import jh3.p;
import jh3.q;
import nh5.a;
import r75.a0;

/* loaded from: classes10.dex */
public final class MallFormView extends LinearLayout implements View.OnFocusChangeListener, a0 {
    public int A;
    public String B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;

    /* renamed from: J */
    public int f145943J;
    public int K;
    public boolean L;

    /* renamed from: d */
    public TextView f145944d;

    /* renamed from: e */
    public TextView f145945e;

    /* renamed from: f */
    public EditText f145946f;

    /* renamed from: g */
    public WalletIconImageView f145947g;

    /* renamed from: h */
    public TextView f145948h;

    /* renamed from: i */
    public q f145949i;

    /* renamed from: m */
    public View.OnFocusChangeListener f145950m;

    /* renamed from: n */
    public View.OnClickListener f145951n;

    /* renamed from: o */
    public b f145952o;

    /* renamed from: p */
    public int f145953p;

    /* renamed from: q */
    public String f145954q;

    /* renamed from: r */
    public int f145955r;

    /* renamed from: s */
    public String f145956s;

    /* renamed from: t */
    public int f145957t;

    /* renamed from: u */
    public int f145958u;

    /* renamed from: v */
    public int f145959v;

    /* renamed from: w */
    public String f145960w;

    /* renamed from: x */
    public int f145961x;

    /* renamed from: y */
    public String f145962y;

    /* renamed from: z */
    public int f145963z;

    public MallFormView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f145944d = null;
        this.f145945e = null;
        this.f145946f = null;
        this.f145947g = null;
        this.f145948h = null;
        this.f145949i = null;
        this.f145950m = null;
        this.f145951n = null;
        this.f145952o = null;
        this.f145953p = -1;
        this.f145954q = "";
        this.f145955r = 0;
        this.f145956s = "";
        this.f145957t = 8;
        this.f145958u = -1;
        this.f145959v = 4;
        this.f145960w = "";
        this.f145961x = 8;
        this.f145962y = "";
        this.f145963z = 19;
        this.A = R.color.a0c;
        this.B = "";
        this.C = Integer.MAX_VALUE;
        this.D = 1;
        this.E = R.drawable.ap3;
        this.F = true;
        this.G = false;
        this.H = true;
        this.I = 1;
        this.f145943J = 5;
        this.K = R.color.vt;
        this.L = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178365d, i16, 0);
        this.f145953p = typedArrayObtainStyledAttributes.getResourceId(17, this.f145953p);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(23, 0);
        if (resourceId != 0) {
            this.f145954q = context.getString(resourceId);
        }
        this.f145958u = typedArrayObtainStyledAttributes.getResourceId(14, this.f145958u);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(21, 0);
        if (resourceId2 != 0) {
            this.f145960w = context.getString(resourceId2);
        }
        this.f145959v = typedArrayObtainStyledAttributes.getInteger(15, this.f145959v);
        this.f145955r = typedArrayObtainStyledAttributes.getInteger(25, this.f145955r);
        this.f145961x = typedArrayObtainStyledAttributes.getInteger(22, this.f145961x);
        this.f145957t = typedArrayObtainStyledAttributes.getInteger(20, this.f145957t);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(18, 0);
        if (resourceId3 != 0) {
            this.f145956s = context.getString(resourceId3);
        }
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (resourceId4 != 0) {
            this.f145962y = context.getString(resourceId4);
        }
        this.f145963z = typedArrayObtainStyledAttributes.getInteger(7, this.f145963z);
        this.A = typedArrayObtainStyledAttributes.getColor(13, this.A);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(12, 0);
        if (resourceId5 != 0) {
            this.B = context.getString(resourceId5);
        }
        this.C = typedArrayObtainStyledAttributes.getInteger(10, this.C);
        this.D = typedArrayObtainStyledAttributes.getInteger(11, this.D);
        this.E = typedArrayObtainStyledAttributes.getResourceId(2, this.E);
        this.F = typedArrayObtainStyledAttributes.getBoolean(4, this.F);
        this.G = typedArrayObtainStyledAttributes.getBoolean(3, this.G);
        this.H = typedArrayObtainStyledAttributes.getBoolean(4, this.H);
        this.I = typedArrayObtainStyledAttributes.getInteger(0, this.I);
        this.f145943J = typedArrayObtainStyledAttributes.getInteger(1, this.f145943J);
        this.K = typedArrayObtainStyledAttributes.getInteger(9, this.K);
        typedArrayObtainStyledAttributes.recycle();
        a.g(null, this.f145953p > 0);
        setOrientation(1);
        View.inflate(context, this.f145953p, this);
        this.f145944d = (TextView) findViewById(R.id.jb1);
        this.f145945e = (TextView) findViewById(R.id.j_h);
        this.f145946f = (EditText) findViewById(R.id.j9h);
        this.f145947g = (WalletIconImageView) findViewById(R.id.j9w);
        this.f145948h = (TextView) findViewById(R.id.jb0);
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        if (view != null && view.getVisibility() == 0) {
            Rect rect = new Rect();
            view.getHitRect(rect);
            if (view == this.f145947g) {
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

    public boolean b() {
        EditText editText = this.f145946f;
        if (editText == null) {
            m2.e("MicroMsg.WalletFormView", "hy: no content edit text. true as default", null);
            return true;
        }
        int length = editText.getText() == null ? 0 : this.f145946f.getText().length();
        if (length > this.C || length < this.D) {
            return false;
        }
        b bVar = this.f145952o;
        if (bVar == null) {
            return true;
        }
        ((c) bVar).getClass();
        return PhoneNumberUtils.isGlobalPhoneNumber(ih3.b.a(getText().toString()));
    }

    public void c() {
        EditText editText;
        if (this.f145947g != null && !x8.K0(getText()) && (editText = this.f145946f) != null && editText.isEnabled() && this.f145946f.isClickable() && this.f145946f.isFocusable() && this.f145946f.isFocused()) {
            this.f145947g.setToClearState(new l(this));
            return;
        }
        WalletIconImageView walletIconImageView = this.f145947g;
        if (walletIconImageView != null) {
            walletIconImageView.t();
        }
    }

    public EditText getContentEditText() {
        return this.f145946f;
    }

    public jh3.a getEventDelegate() {
        return null;
    }

    public WalletIconImageView getInfoIv() {
        return this.f145947g;
    }

    public int getInputLength() {
        EditText editText = this.f145946f;
        if (editText != null) {
            return editText.getText().length();
        }
        return 0;
    }

    public q getInputValidChangeListener() {
        return this.f145949i;
    }

    public KeyListener getKeyListener() {
        EditText editText = this.f145946f;
        if (editText != null) {
            return editText.getKeyListener();
        }
        m2.s("MicroMsg.WalletFormView", "hy: no content et", null);
        return null;
    }

    public b getLogicDelegate() {
        return this.f145952o;
    }

    public int getMaxInputLength() {
        return this.C;
    }

    public int getMinInputLength() {
        return this.D;
    }

    public TextView getPrefilledTv() {
        return this.f145945e;
    }

    public String getText() {
        EditText editText = this.f145946f;
        if (editText == null) {
            m2.e("MicroMsg.WalletFormView", "hy: no content et. return nil", null);
            return "";
        }
        String string = editText.getText().toString();
        b bVar = this.f145952o;
        if (bVar == null) {
            return string;
        }
        bVar.getClass();
        ((c) this.f145952o).getClass();
        return string == null ? "" : string.replaceAll(" ", "");
    }

    public TextView getTipsTv() {
        return this.f145948h;
    }

    public TextView getTitleTv() {
        return this.f145944d;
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
        if (getTitleTv() != null) {
            getTitleTv().setText(this.f145954q);
            getTitleTv().setVisibility(this.f145955r);
        }
        if (getPrefilledTv() != null) {
            getPrefilledTv().setText(this.f145956s);
            getPrefilledTv().setVisibility(this.f145957t);
        }
        if (getInfoIv() != null) {
            getInfoIv().setImageResource(this.f145958u);
            getInfoIv().setVisibility(this.f145959v);
        }
        if (getTipsTv() != null) {
            getTipsTv().setText(this.f145960w);
            getTipsTv().setVisibility(this.f145961x);
        }
        getContext();
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setHint(this.f145962y);
            this.f145946f.setGravity(this.f145963z);
            this.f145946f.setTextColor(this.A);
            setText(this.B);
            this.f145946f.setBackgroundResource(this.E);
            this.f145946f.setEnabled(this.F);
            this.f145946f.setFocusable(this.H);
            this.f145946f.setClickable(this.G);
            this.f145946f.setHintTextColor(this.K);
            setImeOptions(this.f145943J);
            setInputType(this.I);
            this.f145946f.addTextChangedListener(new k(this));
            this.f145946f.setOnFocusChangeListener(this);
        }
        c();
        EditText editText2 = this.f145946f;
        if (editText2 != null) {
            int i16 = this.I;
            if (i16 == 2) {
                editText2.setKeyListener(new m(this));
            } else if (i16 == 4) {
                editText2.setKeyListener(new n(this));
            } else if (i16 == 128) {
                editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.f145946f.setKeyListener(new o(this));
                this.f145946f.setRawInputType(18);
            } else if (i16 == 3) {
                editText2.setKeyListener(new p(this));
            } else {
                editText2.setInputType(i16);
            }
            if (this.C != -1) {
                this.f145946f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.C)});
            }
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f145950m;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        if (b()) {
            TextView textView = this.f145944d;
            if (textView != null) {
                textView.setEnabled(true);
            }
        } else {
            TextView textView2 = this.f145944d;
            if (textView2 != null) {
                textView2.setEnabled(false);
            }
        }
        c();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        EditText editText = this.f145946f;
        if (editText != null && a(editText, motionEvent) && !this.f145946f.isClickable()) {
            return true;
        }
        if (!a(this.f145947g, motionEvent) || motionEvent.getAction() != 1) {
            return false;
        }
        this.f145947g.performClick();
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public void setEventDelegate(jh3.a aVar) {
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setFilters(inputFilterArr);
        }
    }

    public void setHint(String str) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public void setImeOptions(int i16) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setImeOptions(i16);
        }
    }

    public void setInputType(int i16) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setInputType(i16);
        }
    }

    public void setKeyListener(KeyListener keyListener) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setKeyListener(keyListener);
        }
    }

    public void setLogicDelegate(b bVar) {
        this.f145952o = bVar;
    }

    public void setMaxInputLength(int i16) {
        this.C = i16;
    }

    public void setMinInputLength(int i16) {
        this.D = i16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f145946f.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f145950m = onFocusChangeListener;
    }

    public void setOnInfoIvClickListener(View.OnClickListener onClickListener) {
        this.f145951n = onClickListener;
        if (getInfoIv() != null) {
            getInfoIv().setOnClickListener(this.f145951n);
        }
    }

    public void setOnInputValidChangeListener(q qVar) {
        this.f145949i = qVar;
    }

    public void setSelection(int i16) {
        EditText editText = this.f145946f;
        if (editText != null) {
            editText.setSelection(i16);
        }
    }

    public void setText(String str) {
        if (this.f145946f != null) {
            b bVar = this.f145952o;
            if (bVar != null) {
                bVar.getClass();
            }
            this.f145946f.setText(str);
            this.f145946f.setSelection(getInputLength());
        }
    }

    public MallFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
