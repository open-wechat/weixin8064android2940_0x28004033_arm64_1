package com.tencent.mm.plugin.label.ui.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.MMEditText;
import is4.a;
import oz2.l1;
import tz2.d;
import tz2.e;
import tz2.f;
import tz2.g;
import tz2.h;
import tz2.i;
import x90.x;

/* loaded from: classes7.dex */
public class InputClearablePreference extends Preference {
    public String K;
    public String L;
    public String M;
    public String N;
    public int P;
    public boolean Q;
    public MMEditText R;
    public ImageView S;
    public TextView T;
    public int U;
    public h V;

    public InputClearablePreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.U = a.h(this.f186180d, R.dimen.f36665h2);
        this.R = (MMEditText) view.findViewById(R.id.d98);
        this.S = (ImageView) view.findViewById(R.id.f40661ct2);
        this.T = (TextView) view.findViewById(R.id.dhb);
        MMEditText mMEditText = this.R;
        if (mMEditText != null) {
            mMEditText.setFilters(new InputFilter[]{new i(this)});
        }
        this.R.addTextChangedListener(new d(this));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.K);
        sb6.append("");
        V(this.K);
        if (!x8.K0(this.K)) {
            this.R.setSelection(this.K.length());
        }
        if (this.Q) {
            new q3().postDelayed(new g(this), 0L);
        }
        this.R.setHint(this.L);
        this.S.setOnClickListener(new e(this));
        TextView textView = this.T;
        if (textView != null) {
            textView.setOnTouchListener(new f(this));
        }
    }

    public final void T(String str) {
        if (x8.K0(str)) {
            return;
        }
        int iF = com.tencent.mm.ui.tools.q3.f(str);
        int i16 = this.P;
        boolean z16 = iF > i16;
        int iB = com.tencent.mm.ui.tools.q3.b(i16, "");
        int iD = com.tencent.mm.ui.tools.q3.d(this.P, str);
        TextView textView = this.T;
        if (textView != null) {
            if (z16) {
                textView.setText(String.format(this.M, Integer.valueOf(iB), Integer.valueOf(iD)));
                this.T.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        h hVar = this.V;
        if (hVar != null) {
            boolean z17 = iF <= this.P;
            ContactLabelEditUI contactLabelEditUI = ((l1) hVar).f323360a;
            if (contactLabelEditUI.f134757u || !contactLabelEditUI.f134758v) {
                contactLabelEditUI.enableOptionMenu(z17);
            } else {
                contactLabelEditUI.enableOptionMenu(false);
                contactLabelEditUI.f134758v = false;
            }
        }
    }

    public void V(String str) {
        this.K = str;
        if (this.R == null || x8.K0(str)) {
            return;
        }
        x xVar = (x) n0.c(x.class);
        this.R.setText(((w90.e) xVar).Ia(this.f186180d, this.K, this.U));
        T(this.K);
    }

    public InputClearablePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InputClearablePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
