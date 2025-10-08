package com.tencent.mm.ui.tools;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public interface v2 {
    boolean a();

    void b();

    boolean c();

    boolean d();

    void e(boolean z16);

    void f(boolean z16);

    String getSearchContent();

    void setAutoMatchKeywords(boolean z16);

    void setBackClickCallback(n nVar);

    void setCallBack(o oVar);

    void setEditTextEnabled(boolean z16);

    void setFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener);

    void setHint(CharSequence charSequence);

    void setImeScene(int i16);

    void setKeywords(ArrayList arrayList);

    void setNotRealCallBack(q7 q7Var);

    void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener);

    void setSearchContent(String str);

    void setSelectedTag(String str);

    void setStatusBtnEnabled(boolean z16);
}
