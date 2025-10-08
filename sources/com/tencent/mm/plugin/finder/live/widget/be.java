package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class be implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ fe f111336d;

    /* renamed from: e */
    public final /* synthetic */ EditText f111337e;

    public be(fe feVar, EditText editText) {
        this.f111336d = feVar;
        this.f111337e = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        fe feVar = this.f111336d;
        if (z16) {
            EditText editText = feVar.Q;
            if (editText != null) {
                editText.setHintTextColor(feVar.f111497e.getResources().getColor(R.color.FG_2));
                return;
            }
            return;
        }
        EditText editText2 = feVar.Q;
        if (editText2 != null) {
            editText2.setHintTextColor(feVar.f111497e.getResources().getColor(R.color.FG_0));
        }
        EditText editText3 = feVar.Q;
        Editable text = editText3 != null ? editText3.getText() : null;
        boolean z17 = text == null || text.length() == 0;
        EditText editText4 = this.f111337e;
        String string = (z17 ? editText4.getHint() : editText4.getText()).toString();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        feVar.U = string;
        feVar.S(!(string.length() == 0));
    }
}
