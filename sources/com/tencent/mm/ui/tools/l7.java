package com.tencent.mm.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class l7 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SearchViewNotRealTimeHelper f197236d;

    public l7(SearchViewNotRealTimeHelper searchViewNotRealTimeHelper) {
        this.f197236d = searchViewNotRealTimeHelper;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        SearchViewNotRealTimeHelper searchViewNotRealTimeHelper = this.f197236d;
        if (editable == null || editable.length() <= 0) {
            searchViewNotRealTimeHelper.f196902f.setVisibility(8);
            searchViewNotRealTimeHelper.f196903g.setEnabled(false);
        } else {
            searchViewNotRealTimeHelper.f196902f.setVisibility(0);
            searchViewNotRealTimeHelper.f196903g.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
