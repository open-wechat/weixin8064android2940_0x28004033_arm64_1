package com.tencent.mm.ui.tools;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class m7 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ SearchViewNotRealTimeHelper f197262d;

    public m7(SearchViewNotRealTimeHelper searchViewNotRealTimeHelper) {
        this.f197262d = searchViewNotRealTimeHelper;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        SearchViewNotRealTimeHelper searchViewNotRealTimeHelper;
        q7 q7Var;
        if (3 != i16 || (q7Var = (searchViewNotRealTimeHelper = this.f197262d).f196904h) == null) {
            return false;
        }
        ((ck1.j2) q7Var).a(searchViewNotRealTimeHelper.getSearchContent());
        return true;
    }
}
