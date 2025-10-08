package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import r75.a0;
import s55.a;
import tw4.b2;

/* loaded from: classes8.dex */
public class MMFormInputView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public Context f185755d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f185756e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f185757f;

    /* renamed from: g, reason: collision with root package name */
    public final int f185758g;

    /* renamed from: h, reason: collision with root package name */
    public final int f185759h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnFocusChangeListener f185760i;

    public MMFormInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f185758g = -1;
        this.f185759h = -1;
        this.f185760i = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352107i, i16, 0);
        this.f185759h = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f185758g = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(context, resourceId, this);
        this.f185755d = context;
    }

    public void a(TextWatcher textWatcher) {
        EditText editText;
        if (textWatcher == null || (editText = this.f185757f) == null) {
            kk.f("MicroMsg.MMFormInputView", "watcher : %s, contentET : %s", textWatcher, this.f185757f);
        } else {
            editText.addTextChangedListener(textWatcher);
        }
    }

    public EditText getContentEditText() {
        return this.f185757f;
    }

    public Editable getText() {
        EditText editText = this.f185757f;
        if (editText != null) {
            return editText.getText();
        }
        kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        return null;
    }

    public TextView getTitleTextView() {
        return this.f185756e;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        this.f185756e = (TextView) findViewById(R.id.obc);
        EditText editText = (EditText) findViewById(R.id.d98);
        this.f185757f = editText;
        TextView textView = this.f185756e;
        if (textView == null || editText == null) {
            kk.f("MicroMsg.MMFormInputView", "titleTV : %s, contentET : %s", textView, editText);
        } else {
            int i16 = this.f185758g;
            if (i16 != -1) {
                textView.setText(i16);
            }
            int i17 = this.f185759h;
            if (i17 != -1) {
                this.f185757f.setHint(i17);
            }
        }
        EditText editText2 = this.f185757f;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new b2(this));
        }
    }

    public void setFocusListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f185760i = onFocusChangeListener;
    }

    public void setHint(String str) {
        EditText editText = this.f185757f;
        if (editText != null) {
            editText.setHint(str);
        } else {
            kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        }
    }

    public void setImeOption(int i16) {
        EditText editText = this.f185757f;
        if (editText != null) {
            editText.setImeOptions(i16);
        } else {
            kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        }
    }

    public void setInputType(int i16) {
        EditText editText = this.f185757f;
        if (editText != null) {
            editText.setInputType(i16);
        } else {
            kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        }
    }

    public void setText(String str) {
        EditText editText = this.f185757f;
        if (editText != null) {
            editText.setText(str);
        } else {
            kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f185756e;
        if (textView != null) {
            textView.setText(str);
        } else {
            kk.b("MicroMsg.MMFormInputView", "titleTV is null!", new Object[0]);
        }
    }

    public void setHint(int i16) {
        EditText editText = this.f185757f;
        if (editText != null) {
            editText.setHint(i16);
        } else {
            kk.b("MicroMsg.MMFormInputView", "contentET is null!", new Object[0]);
        }
    }

    public void setTitle(int i16) {
        TextView textView = this.f185756e;
        if (textView != null) {
            textView.setText(i16);
        } else {
            kk.b("MicroMsg.MMFormInputView", "titleTV is null!", new Object[0]);
        }
    }

    public MMFormInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
