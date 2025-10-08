package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class p7 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f148580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148582f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f148583g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f148584h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f148585i;

    public p7(TextView textView, RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, com.tencent.mm.ui.widget.dialog.o3 o3Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, ArrayList arrayList) {
        this.f148580d = textView;
        this.f148581e = remittanceRemarkInputHalfPage;
        this.f148582f = o3Var;
        this.f148583g = c0Var;
        this.f148584h = c0Var2;
        this.f148585i = arrayList;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        int length = s16.toString().length();
        Integer numValueOf = Integer.valueOf(length);
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = this.f148581e;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(remittanceRemarkInputHalfPage.f148248e)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        TextView textView = this.f148580d;
        textView.setText(str);
        MMActivity activity = remittanceRemarkInputHalfPage.f148247d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("desc_length_key", String.valueOf(length));
        MMActivity activity2 = remittanceRemarkInputHalfPage.f148247d;
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("desc_max_length_key", String.valueOf(remittanceRemarkInputHalfPage.f148248e));
        int i16 = remittanceRemarkInputHalfPage.f148248e;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148582f;
        kotlin.jvm.internal.c0 c0Var = this.f148583g;
        if (length > i16) {
            o3Var.b(false);
            textView.setTextColor(remittanceRemarkInputHalfPage.f148247d.getResources().getColor(R.color.f35373ac));
            textView.setVisibility(0);
            if (!c0Var.f292771d && remittanceRemarkInputHalfPage.f148250g == f7.f148410d) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22750, 6, remittanceRemarkInputHalfPage.f148249f);
            }
            c0Var.f292771d = true;
        } else {
            o3Var.b(true);
            textView.setVisibility(4);
            c0Var.f292771d = false;
        }
        kotlin.jvm.internal.c0 c0Var2 = this.f148584h;
        if (c0Var2.f292771d) {
            c0Var2.f292771d = false;
            return;
        }
        ArrayList arrayList = this.f148585i;
        if (arrayList.isEmpty() || !kotlin.jvm.internal.o.b(ph5.n0.g0(arrayList), "1")) {
            arrayList.add("1");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
