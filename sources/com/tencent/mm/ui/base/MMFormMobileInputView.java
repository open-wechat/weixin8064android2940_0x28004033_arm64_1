package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import r75.a0;
import s55.a;
import tw4.c2;
import tw4.d2;
import tw4.e2;
import tw4.f2;
import y45.h1;

/* loaded from: classes6.dex */
public class MMFormMobileInputView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public Context f185761d;

    /* renamed from: e, reason: collision with root package name */
    public EditText f185762e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f185763f;

    /* renamed from: g, reason: collision with root package name */
    public final int f185764g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f185765h;

    /* renamed from: i, reason: collision with root package name */
    public String f185766i;

    /* renamed from: m, reason: collision with root package name */
    public String f185767m;

    public MMFormMobileInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f185764g = -1;
        this.f185766i = "";
        this.f185767m = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352107i, i16, 0);
        this.f185764g = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        ad.b(context).inflate(R.layout.byl, this);
        this.f185761d = context;
    }

    public void a(boolean z16) {
        EditText editText = this.f185762e;
        this.f185765h = new int[]{editText.getPaddingLeft(), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom()};
        if (z16) {
            this.f185762e.setBackgroundResource(R.drawable.c7a);
        } else {
            this.f185762e.setBackgroundResource(R.drawable.c7b);
        }
        EditText editText2 = this.f185762e;
        int[] iArr = this.f185765h;
        if (iArr != null) {
            editText2.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        EditText editText3 = this.f185763f;
        this.f185765h = new int[]{editText3.getPaddingLeft(), editText3.getPaddingTop(), editText3.getPaddingRight(), editText3.getPaddingBottom()};
        if (z16) {
            this.f185763f.setBackgroundResource(R.drawable.c7a);
        } else {
            this.f185763f.setBackgroundResource(R.drawable.c7b);
        }
        EditText editText4 = this.f185763f;
        int[] iArr2 = this.f185765h;
        if (iArr2 != null) {
            editText4.setPadding(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        }
    }

    public String getCountryCode() {
        EditText editText = this.f185762e;
        return editText != null ? editText.getText().toString().trim() : "";
    }

    public EditText getCountryCodeEditText() {
        return this.f185762e;
    }

    public String getMobileNumber() {
        EditText editText = this.f185763f;
        return editText != null ? g5.h(editText.getText().toString()) : "";
    }

    public EditText getMobileNumberEditText() {
        return this.f185763f;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f185762e = (EditText) findViewById(R.id.cjw);
        EditText editText = (EditText) findViewById(R.id.jn8);
        this.f185763f = editText;
        EditText editText2 = this.f185762e;
        if (editText2 == null || editText == null) {
            m2.s("MicroMsg.MMFormMobileInputView", "countryCodeET : %s, mobileNumberET : %s", editText2, editText);
        } else {
            int i16 = this.f185764g;
            if (i16 != -1) {
                editText.setHint(i16);
            }
        }
        EditText editText3 = this.f185762e;
        if (editText3 == null || this.f185763f == null) {
            return;
        }
        if (editText3.hasFocus() || this.f185763f.hasFocus()) {
            a(true);
        } else {
            a(false);
        }
        c2 c2Var = new c2(this);
        this.f185762e.setOnFocusChangeListener(c2Var);
        this.f185763f.setOnFocusChangeListener(c2Var);
        EditText editText4 = this.f185763f;
        editText4.addTextChangedListener(new h1(editText4, null, 20));
        this.f185763f.addTextChangedListener(new d2(this));
        this.f185762e.addTextChangedListener(new e2(this));
    }

    public void setCountryCode(String str) {
        EditText editText = this.f185762e;
        if (editText != null) {
            editText.setText(str);
        } else {
            m2.e("MicroMsg.MMFormMobileInputView", "countryCodeET is null!", null);
        }
    }

    public void setHint(String str) {
        EditText editText = this.f185763f;
        if (editText != null) {
            editText.setHint(str);
        } else {
            m2.e("MicroMsg.MMFormMobileInputView", "mobileNumberET is null!", null);
        }
    }

    public void setMobileNumber(String str) {
        EditText editText = this.f185763f;
        if (editText != null) {
            editText.setText(str);
        } else {
            m2.e("MicroMsg.MMFormMobileInputView", "mobileNumberET is null!", null);
        }
    }

    public void setOnCountryCodeChangedListener(f2 f2Var) {
    }

    public MMFormMobileInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
