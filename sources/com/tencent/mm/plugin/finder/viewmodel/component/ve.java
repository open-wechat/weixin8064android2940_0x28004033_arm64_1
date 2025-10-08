package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class ve implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ze f128103d;

    /* renamed from: e */
    public final /* synthetic */ TextView f128104e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f128105f;

    /* renamed from: g */
    public final /* synthetic */ String f128106g;

    public ve(ze zeVar, TextView textView, kotlin.jvm.internal.h0 h0Var, String str) {
        this.f128103d = zeVar;
        this.f128104e = textView;
        this.f128105f = h0Var;
        this.f128106g = str;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        String string;
        cr4 cr4Var = (cr4) obj;
        String str = this.f128106g;
        ze zeVar = this.f128103d;
        kotlin.jvm.internal.h0 h0Var = this.f128105f;
        if (cr4Var != null) {
            zeVar.f128494n = cr4Var;
            if (!TextUtils.isEmpty(cr4Var.getString(0))) {
                cr4 cr4Var2 = zeVar.f128494n;
                if (cr4Var2 == null || (string = cr4Var2.getString(0)) == null) {
                    string = "";
                }
            } else if (TextUtils.isEmpty(cr4Var.getString(1)) || TextUtils.isEmpty(cr4Var.getString(2))) {
                string = str;
            } else {
                string = cr4Var.getString(1) + " - " + cr4Var.getString(2);
                kotlin.jvm.internal.o.d(string);
            }
            h0Var.f292782d = string;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            h0Var.f292782d = str;
        }
        float dimension = zeVar.getContext().getResources().getDimension(R.dimen.gz);
        TextView textView = this.f128104e;
        textView.setTextSize(0, dimension);
        textView.setText((CharSequence) h0Var.f292782d);
        textView.requestLayout();
    }
}
