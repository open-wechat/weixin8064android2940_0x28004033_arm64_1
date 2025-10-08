package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class gm implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ View f124263d;

    /* renamed from: e */
    public final /* synthetic */ MMEditText f124264e;

    /* renamed from: f */
    public final /* synthetic */ om f124265f;

    /* renamed from: g */
    public final /* synthetic */ Context f124266g;

    public gm(View view, MMEditText mMEditText, om omVar, Context context) {
        this.f124263d = view;
        this.f124264e = mMEditText;
        this.f124265f = omVar;
        this.f124266g = context;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if ((editable != null ? editable.length() : -1) > 8 && editable != null) {
            editable.delete(editable.length() - 1, editable.length());
        }
        View view = this.f124263d;
        TextView textView = (TextView) view.findViewById(R.id.jda);
        if (textView != null) {
            MMEditText mMEditText = this.f124264e;
            int i16 = mMEditText.getText().toString().length() == 0 ? -1 : Integer.parseInt(mMEditText.getText().toString());
            om omVar = this.f124265f;
            Context context = this.f124266g;
            if (i16 == -1 || (i16 <= omVar.f124772h && i16 >= 1)) {
                textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView.setText(context.getString(R.string.cz5, Integer.valueOf(omVar.f124772h)));
                ((Button) view.findViewById(R.id.b2z)).setEnabled(i16 != -1);
            } else {
                textView.setTextColor(context.getResources().getColor(R.color.Red_100));
                textView.setText(context.getString(i16 < 1 ? R.string.cz6 : R.string.cz4, Integer.valueOf(omVar.f124772h)));
                ((Button) view.findViewById(R.id.b2z)).setEnabled(false);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
