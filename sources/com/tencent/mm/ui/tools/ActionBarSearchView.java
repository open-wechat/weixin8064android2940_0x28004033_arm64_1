package com.tencent.mm.ui.tools;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.AutoMatchKeywordEditText;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class ActionBarSearchView extends LinearLayout implements v2 {

    /* renamed from: u */
    public static final /* synthetic */ int f196738u = 0;

    /* renamed from: d */
    public View f196739d;

    /* renamed from: e */
    public ActionBarEditText f196740e;

    /* renamed from: f */
    public WeImageButton f196741f;

    /* renamed from: g */
    public p f196742g;

    /* renamed from: h */
    public boolean f196743h;

    /* renamed from: i */
    public zb f196744i;

    /* renamed from: m */
    public View f196745m;

    /* renamed from: n */
    public o f196746n;

    /* renamed from: o */
    public n f196747o;

    /* renamed from: p */
    public final TextWatcher f196748p;

    /* renamed from: q */
    public final View.OnFocusChangeListener f196749q;

    /* renamed from: r */
    public View.OnFocusChangeListener f196750r;

    /* renamed from: s */
    public final View.OnClickListener f196751s;

    /* renamed from: t */
    public final View.OnClickListener f196752t;

    public static class ActionBarEditText extends AutoMatchKeywordEditText {
        public ActionBarEditText(Context context, AttributeSet attributeSet, int i16) {
            super(context, attributeSet, i16);
        }

        @Override // com.tencent.mm.ui.widget.AutoMatchKeywordEditText, com.tencent.mm.ui.widget.MMEditText, d55.g
        public d55.g getRealEditText() {
            return this;
        }

        public void setSearchView(ActionBarSearchView actionBarSearchView) {
        }

        public ActionBarEditText(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public ActionBarSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196742g = p.CLEAR;
        this.f196743h = false;
        this.f196748p = new f(this);
        this.f196749q = new g(this);
        this.f196751s = new h(this);
        this.f196752t = new i(this);
        g();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean a() {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            return actionBarEditText.hasFocus();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void b() {
        this.f196740e.clearFocus();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean c() {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            return actionBarEditText.requestFocus();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean d() {
        return this instanceof com.tencent.mm.plugin.fts.ui.widget.n;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void e(boolean z16) {
        if (z16 && z16 != this.f196743h) {
            j(p.VOICE_SEARCH);
        }
        this.f196743h = z16;
        l();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void f(boolean z16) {
        if (z16) {
            this.f196740e.setText("");
            return;
        }
        ActionBarEditText actionBarEditText = this.f196740e;
        TextWatcher textWatcher = this.f196748p;
        actionBarEditText.removeTextChangedListener(textWatcher);
        this.f196740e.setText("");
        this.f196740e.addTextChangedListener(textWatcher);
    }

    public final void g() {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(getLayoutId(), (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.b5i);
        this.f196739d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f196752t);
        ActionBarEditText actionBarEditText = (ActionBarEditText) findViewById(R.id.d98);
        this.f196740e = actionBarEditText;
        this.f196744i = new zb(actionBarEditText);
        this.f196740e.setSearchView(this);
        this.f196745m = (WeImageView) findViewById(R.id.meb);
        this.f196740e.post(new j(this));
        this.f196741f = (WeImageButton) findViewById(R.id.nhn);
        this.f196740e.addTextChangedListener(this.f196748p);
        this.f196740e.setOnKeyListener(new k(this));
        this.f196740e.setOnSelectionChangeListener(new l(this));
        this.f196740e.setOnFocusChangeListener(this.f196749q);
        if (!(this instanceof com.tencent.mm.plugin.fts.ui.widget.n)) {
            a45.f fVarB = a45.f.b(this.f196740e);
            fVarB.f1004f = 0;
            fVarB.f1003e = 100;
            fVarB.d(null);
        }
        this.f196741f.setOnClickListener(this.f196751s);
        View view = this.f196745m;
        if (view != null) {
            view.setOnClickListener(new m(this));
        }
        if ((getContext() instanceof VASActivity) && ((VASActivity) getContext()).isFragmentMode()) {
            this.f196740e.setImeOptions(6);
        }
    }

    public ActionBarEditText getEditText() {
        return this.f196740e;
    }

    public int getLayoutId() {
        return R.layout.bh;
    }

    public int getLineCount() {
        return this.f196740e.getLineCount();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public String getSearchContent() {
        return this.f196740e.getEditableText() != null ? this.f196740e.getEditableText().toString() : "";
    }

    public int getSelectionEnd() {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            return actionBarEditText.getSelectionEnd();
        }
        return -1;
    }

    public int getSelectionStart() {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            return actionBarEditText.getSelectionStart();
        }
        return -1;
    }

    public WeImageButton getStatusBtn() {
        return this.f196741f;
    }

    public void h(boolean z16) {
    }

    public void i(p pVar) {
    }

    public void j(p pVar) {
    }

    public void k() {
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f196740e, 0);
    }

    public final void l() {
        this.f196741f.setImportantForAccessibility(1);
        Editable editableText = this.f196740e.getEditableText();
        p pVar = p.CLEAR;
        if (editableText != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f196740e.getEditableText().toString())) {
            this.f196741f.setImageResource(R.raw.xmark_circle_filled);
            this.f196741f.setIconColor(getResources().getColor(R.color.a84));
            this.f196741f.setContentDescription(getContext().getString(R.string.b91));
            this.f196742g = pVar;
            return;
        }
        if (!this.f196743h) {
            this.f196741f.setImageResource(0);
            this.f196741f.setImportantForAccessibility(2);
            this.f196742g = pVar;
        } else {
            this.f196741f.setImageResource(R.drawable.b9v);
            this.f196741f.setContentDescription(getContext().getString(R.string.ie3));
            this.f196741f.setIconColor(getResources().getColor(R.color.FG_0));
            this.f196742g = p.VOICE_SEARCH;
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setAutoMatchKeywords(boolean z16) {
        zb zbVar = this.f196744i;
        if (zbVar != null) {
            zbVar.f197577e = z16;
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setBackClickCallback(n nVar) {
        this.f196747o = nVar;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setCallBack(o oVar) {
        this.f196746n = oVar;
    }

    public void setEditTextClickListener(View.OnClickListener onClickListener) {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            actionBarEditText.setFocusable(false);
            this.f196740e.setOnClickListener(onClickListener);
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setEditTextEnabled(boolean z16) {
        this.f196740e.setEnabled(z16);
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f196750r = onFocusChangeListener;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setHint(CharSequence charSequence) {
        this.f196740e.setHint(charSequence);
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setImeScene(int i16) {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            actionBarEditText.getInputExtras(true).putInt("wechat_scene", i16);
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setKeywords(ArrayList<String> arrayList) {
        EditText editText;
        zb zbVar = this.f196744i;
        if (zbVar != null) {
            zbVar.f197575c = arrayList;
            if (!zbVar.f197577e || (editText = (EditText) zbVar.f197574b.get()) == null) {
                return;
            }
            zb.b(editText, zbVar.f197575c);
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setNotRealCallBack(q7 q7Var) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f196740e.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setSearchContent(String str) {
        if (str == null) {
            str = "";
        }
        this.f196740e.setText(str);
        this.f196740e.setSelection(str.length());
    }

    public void setSearchTipIcon(int i16) {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            actionBarEditText.setCompoundDrawables(com.tencent.mm.sdk.platformtools.a3.f181964e.getDrawable(i16), null, null, null);
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setSelectedTag(String str) {
        ActionBarEditText actionBarEditText = this.f196740e;
        if (actionBarEditText != null) {
            actionBarEditText.setCompoundDrawables(new q(this, this.f196740e, str), null, null, null);
            this.f196740e.setHint("");
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setStatusBtnEnabled(boolean z16) {
        this.f196741f.setEnabled(z16);
    }

    public void setText(String str) {
        this.f196740e.setText(str);
        ActionBarEditText actionBarEditText = this.f196740e;
        actionBarEditText.setSelection(actionBarEditText.getEditableText().length());
    }

    public ActionBarSearchView(Context context) {
        super(context);
        this.f196742g = p.CLEAR;
        this.f196743h = false;
        this.f196748p = new f(this);
        this.f196749q = new g(this);
        this.f196751s = new h(this);
        this.f196752t = new i(this);
        g();
    }
}
