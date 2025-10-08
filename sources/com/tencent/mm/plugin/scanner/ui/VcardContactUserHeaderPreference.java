package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class VcardContactUserHeaderPreference extends Preference {
    public TextView K;
    public TextView L;
    public TextView M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public final Context S;

    public VcardContactUserHeaderPreference(Context context) {
        super(context);
        this.S = context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.VcardContactUserHeaderPreference", "onbindview", null);
        TextView textView = (TextView) view.findViewById(R.id.owr);
        String str = this.N;
        if (str != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.ows);
        this.K = textView2;
        String str2 = this.P;
        Context context = this.S;
        if (str2 != null) {
            textView2.setText(context.getString(R.string.k5l, str2));
            this.K.setVisibility(0);
        }
        TextView textView3 = (TextView) view.findViewById(R.id.owt);
        this.L = textView3;
        String str3 = this.Q;
        if (str3 != null) {
            textView3.setText(context.getString(R.string.k5q, str3));
            this.L.setVisibility(0);
        }
        TextView textView4 = (TextView) view.findViewById(R.id.owu);
        this.M = textView4;
        String str4 = this.R;
        if (str4 != null) {
            textView4.setText(context.getString(R.string.k5r, str4));
            this.M.setVisibility(0);
        }
    }

    public VcardContactUserHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S = context;
    }

    public VcardContactUserHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.S = context;
    }
}
