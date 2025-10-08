package com.tencent.mm.ui.tools;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class SearchViewNotRealTimeHelper extends LinearLayout implements v2 {

    /* renamed from: d, reason: collision with root package name */
    public View f196900d;

    /* renamed from: e, reason: collision with root package name */
    public EditText f196901e;

    /* renamed from: f, reason: collision with root package name */
    public ImageButton f196902f;

    /* renamed from: g, reason: collision with root package name */
    public Button f196903g;

    /* renamed from: h, reason: collision with root package name */
    public q7 f196904h;

    /* renamed from: i, reason: collision with root package name */
    public n f196905i;

    public SearchViewNotRealTimeHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean a() {
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void b() {
        this.f196901e.clearFocus();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean c() {
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public boolean d() {
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void e(boolean z16) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void f(boolean z16) {
        if (z16) {
            this.f196901e.setText("");
        } else {
            this.f196901e.setText("");
        }
    }

    public final void g() {
        ad.b(getContext()).inflate(R.layout.f44013bi, (ViewGroup) this, true);
        this.f196901e = (EditText) findViewById(R.id.d98);
        this.f196902f = (ImageButton) findViewById(R.id.nhn);
        this.f196900d = findViewById(R.id.f39064bd);
        Button button = (Button) findViewById(R.id.b2z);
        this.f196903g = button;
        button.setEnabled(false);
        this.f196901e.addTextChangedListener(new l7(this));
        this.f196901e.setOnEditorActionListener(new m7(this));
        a45.f fVarB = a45.f.b(this.f196901e);
        fVarB.f1004f = 0;
        fVarB.f1003e = 100;
        fVarB.d(null);
        this.f196902f.setOnClickListener(new n7(this));
        this.f196900d.setOnClickListener(new o7(this));
        this.f196903g.setOnClickListener(new p7(this));
    }

    @Override // com.tencent.mm.ui.tools.v2
    public String getSearchContent() {
        Editable editableText = this.f196901e.getEditableText();
        return editableText == null ? "" : editableText.toString();
    }

    public int getSelectionEnd() {
        return -1;
    }

    public int getSelectionStart() {
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return false;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setAutoMatchKeywords(boolean z16) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setBackClickCallback(n nVar) {
        this.f196905i = nVar;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setCallBack(o oVar) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setEditTextEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setHint(CharSequence charSequence) {
        setSearchHint(charSequence);
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setImeScene(int i16) {
        EditText editText = this.f196901e;
        if (editText != null) {
            editText.getInputExtras(true).putInt("wechat_scene", i16);
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setKeywords(ArrayList<String> arrayList) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setNotRealCallBack(q7 q7Var) {
        this.f196904h = q7Var;
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
    }

    public void setSearchBtnText(CharSequence charSequence) {
        this.f196903g.setText(charSequence);
    }

    public void setSearchColor(int i16) {
        this.f196901e.setTextColor(i16);
    }

    public void setSearchContent(CharSequence charSequence) {
        this.f196901e.setText("");
        this.f196901e.append(charSequence);
    }

    public void setSearchHint(CharSequence charSequence) {
        this.f196901e.setHint(charSequence);
    }

    public void setSearchHintColor(int i16) {
        this.f196901e.setHintTextColor(i16);
    }

    public void setSearchIcon(int i16) {
        this.f196901e.setCompoundDrawablesWithIntrinsicBounds(i16, 0, 0, 0);
    }

    public void setSearchTipIcon(int i16) {
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setSelectedTag(String str) {
    }

    public void setShowBackIcon(boolean z16) {
        View view = this.f196900d;
        if (view != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper", "setShowBackIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper", "setShowBackIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper", "setShowBackIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/tools/SearchViewNotRealTimeHelper", "setShowBackIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setStatusBtnEnabled(boolean z16) {
    }

    public void setCallBack(q7 q7Var) {
        this.f196904h = q7Var;
    }

    public SearchViewNotRealTimeHelper(Context context) {
        super(context);
        g();
    }

    @Override // com.tencent.mm.ui.tools.v2
    public void setSearchContent(String str) {
        setSearchContent((CharSequence) str);
    }
}
