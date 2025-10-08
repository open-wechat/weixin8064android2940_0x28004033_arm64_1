package com.tencent.mm.plugin.aa.ui;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class f1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68443d;

    public f1(AARemittanceUI aARemittanceUI) {
        this.f68443d = aARemittanceUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        double dF = x8.F(string, 0.0d);
        AARemittanceUI aARemittanceUI = this.f68443d;
        if (!aARemittanceUI.f68279p.n() || dF < 0.01d) {
            aARemittanceUI.f68276m.e(false);
            AppCompatActivity activity = aARemittanceUI.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((iz0.b) d05.z.f207384a.a(activity).a(iz0.b.class)).setValue("REMITTANCE_AA_MONEY_EDIT_FORM_VALUE_KEY", "");
            return;
        }
        aARemittanceUI.f68276m.e(true);
        AppCompatActivity activity2 = aARemittanceUI.getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((iz0.b) d05.z.f207384a.a(activity2).a(iz0.b.class)).setValue("REMITTANCE_AA_MONEY_EDIT_FORM_VALUE_KEY", "\u00a5" + string);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
