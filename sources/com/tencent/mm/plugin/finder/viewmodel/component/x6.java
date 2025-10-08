package com.tencent.mm.plugin.finder.viewmodel.component;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class x6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f128259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f128261f;

    public x6(TextView textView, c75.s0 s0Var, boolean z16) {
        this.f128259d = textView;
        this.f128260e = s0Var;
        this.f128261f = z16;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        int iB = com.tencent.mm.ui.tools.q3.b(w5.a(FinderBulletUIC.B) * 2, s16.toString()) / 2;
        boolean z16 = iB >= 0 && iB < 6;
        c75.s0 s0Var = this.f128260e;
        TextView textView = this.f128259d;
        if (z16) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(String.valueOf(iB));
            }
            if (textView != null) {
                textView.setTextColor(s0Var.f20431e.getResources().getColor(this.f128261f ? R.color.BW_0_Alpha_0_5 : R.color.f36081u4));
                return;
            }
            return;
        }
        if (iB >= 0) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(String.valueOf(iB));
        }
        if (textView != null) {
            textView.setTextColor(s0Var.f20431e.getResources().getColor(R.color.Red_100));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
