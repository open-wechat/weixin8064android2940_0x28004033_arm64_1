package com.tencent.mm.ui.base;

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
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import js4.e;
import r75.a0;
import s55.a;
import tw4.g2;
import tw4.h2;
import tw4.i2;
import tw4.j2;
import tw4.k2;

/* loaded from: classes6.dex */
public class MMFormVerifyCodeInputView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public Context f185773d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f185774e;

    /* renamed from: f, reason: collision with root package name */
    public MMClearEditText f185775f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f185776g;

    /* renamed from: h, reason: collision with root package name */
    public Button f185777h;

    /* renamed from: i, reason: collision with root package name */
    public View f185778i;

    /* renamed from: m, reason: collision with root package name */
    public final int f185779m;

    /* renamed from: n, reason: collision with root package name */
    public final int f185780n;

    /* renamed from: o, reason: collision with root package name */
    public final int f185781o;

    /* renamed from: p, reason: collision with root package name */
    public final int f185782p;

    /* renamed from: q, reason: collision with root package name */
    public int f185783q;

    /* renamed from: r, reason: collision with root package name */
    public e4 f185784r;

    /* renamed from: s, reason: collision with root package name */
    public View.OnFocusChangeListener f185785s;

    /* renamed from: t, reason: collision with root package name */
    public View.OnClickListener f185786t;

    public MMFormVerifyCodeInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f185779m = -1;
        this.f185780n = -1;
        this.f185781o = -1;
        this.f185782p = 60;
        this.f185783q = 60;
        this.f185785s = null;
        this.f185786t = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352107i, i16, 0);
        this.f185780n = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f185779m = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        this.f185781o = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(context, resourceId, this);
        this.f185773d = context;
    }

    public void a() {
        this.f185777h.setVisibility(8);
        this.f185776g.setVisibility(0);
        this.f185776g.setText(getContext().getString(R.string.gwu, Integer.valueOf(this.f185782p)));
        e4 e4Var = this.f185784r;
        if (e4Var != null) {
            e4Var.d();
            this.f185784r.c(1000L, 1000L);
        } else if (getContext() != null) {
            e4 e4Var2 = new e4(getContext().getMainLooper(), (d4) new k2(this), true);
            this.f185784r = e4Var2;
            e4Var2.c(1000L, 1000L);
        } else {
            e4 e4Var3 = this.f185784r;
            if (e4Var3 != null) {
                e4Var3.d();
            }
        }
    }

    public void b() {
        e4 e4Var = this.f185784r;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f185775f.setText("");
        this.f185776g.setVisibility(8);
        this.f185783q = this.f185782p;
        this.f185777h.setVisibility(0);
    }

    public EditText getContentEditText() {
        return this.f185775f;
    }

    public Editable getText() {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            return mMClearEditText.getText();
        }
        m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        return null;
    }

    public TextView getTitleTextView() {
        return this.f185774e;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f185774e = (TextView) findViewById(R.id.obc);
        this.f185775f = (MMClearEditText) findViewById(R.id.d98);
        View viewFindViewById = findViewById(R.id.bxs);
        this.f185778i = viewFindViewById;
        viewFindViewById.setOnClickListener(new g2(this));
        float f16 = e.f284028g;
        if (is4.a.D(getContext()) || f16 > 1.1d) {
            View viewFindViewById2 = findViewById(R.id.o8x);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = findViewById(R.id.mm7);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = findViewById(R.id.hsz);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/ui/base/MMFormVerifyCodeInputView", "prepareContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f185776g = (TextView) findViewById(R.id.f41902ht1);
            this.f185777h = (Button) findViewById(R.id.f41901ht0);
        } else {
            this.f185776g = (TextView) findViewById(R.id.o8x);
            this.f185777h = (Button) findViewById(R.id.mm7);
        }
        this.f185777h.setVisibility(0);
        TextView textView = this.f185774e;
        if (textView == null || this.f185775f == null || this.f185776g == null || this.f185777h == null) {
            m2.s("MicroMsg.MMFormVerifyCodeInputView", "titleTV : %s, contentET : %s, timerTv: %s, sendSmsBtn: %s", textView, this.f185775f, this.f185776g, this.f185777h);
        } else {
            int i16 = this.f185779m;
            if (i16 != -1) {
                textView.setText(i16);
            }
            int i17 = this.f185780n;
            if (i17 != -1) {
                this.f185775f.setHint(i17);
            }
            int i18 = this.f185781o;
            if (i18 != -1) {
                this.f185777h.setText(i18);
            }
        }
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setOnFocusChangeListener(new h2(this));
            this.f185775f.setClearBtnCallBcakListener(new i2(this));
        }
        Button button = this.f185777h;
        if (button != null) {
            button.setOnClickListener(new j2(this));
        }
    }

    public void setFocusListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f185785s = onFocusChangeListener;
    }

    public void setHint(String str) {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setHint(str);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setImeOption(int i16) {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setImeOptions(i16);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setInputType(int i16) {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setInputType(i16);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setSendSmsBtnClickListener(View.OnClickListener onClickListener) {
        this.f185786t = onClickListener;
    }

    public void setSmsBtnText(int i16) {
        Button button = this.f185777h;
        if (button != null) {
            button.setText(i16);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "sendSmsBtn is null!", null);
        }
    }

    public void setText(String str) {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setText(str);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f185774e;
        if (textView != null) {
            textView.setText(str);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "titleTV is null!", null);
        }
    }

    public void setHint(int i16) {
        MMClearEditText mMClearEditText = this.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.setHint(i16);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "contentET is null!", null);
        }
    }

    public void setSmsBtnText(String str) {
        Button button = this.f185777h;
        if (button != null) {
            button.setText(str);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "sendSmsBtn is null!", null);
        }
    }

    public void setTitle(int i16) {
        TextView textView = this.f185774e;
        if (textView != null) {
            textView.setText(i16);
        } else {
            m2.e("MicroMsg.MMFormVerifyCodeInputView", "titleTV is null!", null);
        }
    }

    public MMFormVerifyCodeInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
