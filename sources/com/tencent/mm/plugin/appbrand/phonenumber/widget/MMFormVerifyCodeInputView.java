package com.tencent.mm.plugin.appbrand.phonenumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import mb1.b;
import qd1.m;
import s55.a;

/* loaded from: classes8.dex */
public class MMFormVerifyCodeInputView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f82312d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f82313e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f82314f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f82315g;

    /* renamed from: h, reason: collision with root package name */
    public Button f82316h;

    /* renamed from: i, reason: collision with root package name */
    public final int f82317i;

    /* renamed from: m, reason: collision with root package name */
    public final int f82318m;

    /* renamed from: n, reason: collision with root package name */
    public final int f82319n;

    /* renamed from: o, reason: collision with root package name */
    public final int f82320o;

    /* renamed from: p, reason: collision with root package name */
    public int f82321p;

    /* renamed from: q, reason: collision with root package name */
    public e4 f82322q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f82323r;

    /* renamed from: s, reason: collision with root package name */
    public View.OnFocusChangeListener f82324s;

    /* renamed from: t, reason: collision with root package name */
    public View.OnClickListener f82325t;

    public MMFormVerifyCodeInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f82317i = -1;
        this.f82318m = -1;
        this.f82319n = -1;
        this.f82320o = 60;
        this.f82321p = 60;
        this.f82324s = null;
        this.f82325t = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352107i, i16, 0);
        this.f82318m = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f82317i = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        this.f82319n = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(context, resourceId, this);
        this.f82312d = context;
    }

    public EditText getContentEditText() {
        return this.f82314f;
    }

    public Editable getText() {
        EditText editText = this.f82314f;
        if (editText != null) {
            return editText.getText();
        }
        m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        return null;
    }

    public TextView getTitleTextView() {
        return this.f82313e;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f82313e = (TextView) findViewById(R.id.obc);
        this.f82314f = (EditText) findViewById(R.id.d98);
        this.f82315g = (TextView) findViewById(R.id.o8x);
        Button button = (Button) findViewById(R.id.mm7);
        this.f82316h = button;
        TextView textView = this.f82313e;
        if (textView == null || this.f82314f == null || this.f82315g == null || button == null) {
            m2.s("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "titleTV : %s, contentET : %s, timerTv: %s, sendSmsBtn: %s", textView, this.f82314f, this.f82315g, button);
        } else {
            int i16 = this.f82317i;
            if (i16 != -1) {
                textView.setText(i16);
            }
            int i17 = this.f82318m;
            if (i17 != -1) {
                this.f82314f.setHint(i17);
            }
            int i18 = this.f82319n;
            if (i18 != -1) {
                this.f82316h.setText(i18);
            }
        }
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setOnFocusChangeListener(new mb1.a(this));
        }
        Button button2 = this.f82316h;
        if (button2 != null) {
            m.a(button2, null, null, false, null, null, null, null, null, null, null, null, Integer.valueOf(R.dimen.f36490c9));
            this.f82316h.setOnClickListener(new b(this));
        }
    }

    public void setFocusListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f82324s = onFocusChangeListener;
    }

    public void setHint(String str) {
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setHint(str);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setImeOption(int i16) {
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setImeOptions(i16);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setInputType(int i16) {
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setInputType(i16);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setSendSmsBtnClickListener(View.OnClickListener onClickListener) {
        this.f82325t = onClickListener;
    }

    public void setSmsBtnText(int i16) {
        Button button = this.f82316h;
        if (button != null) {
            button.setText(i16);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "sendSmsBtn is null!", null);
        }
    }

    public void setText(String str) {
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setText(str);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f82313e;
        if (textView != null) {
            textView.setText(str);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "titleTV is null!", null);
        }
    }

    public void setHint(int i16) {
        EditText editText = this.f82314f;
        if (editText != null) {
            editText.setHint(i16);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setSmsBtnText(String str) {
        Button button = this.f82316h;
        if (button != null) {
            button.setText(str);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "sendSmsBtn is null!", null);
        }
    }

    public void setTitle(int i16) {
        TextView textView = this.f82313e;
        if (textView != null) {
            textView.setText(i16);
        } else {
            m2.e("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "titleTV is null!", null);
        }
    }

    public MMFormVerifyCodeInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
