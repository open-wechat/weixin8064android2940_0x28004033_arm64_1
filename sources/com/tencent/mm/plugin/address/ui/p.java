package com.tencent.mm.plugin.address.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class p implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ InvoiceEditView f70238d;

    public p(InvoiceEditView invoiceEditView) {
        this.f70238d = invoiceEditView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        t tVar;
        InvoiceEditView invoiceEditView = this.f70238d;
        if (invoiceEditView.f70052p == 5 && invoiceEditView.f70051o != editable.toString().length()) {
            invoiceEditView.f70051o = editable.toString().length();
            invoiceEditView.setBankNumberValStr(editable.toString());
        }
        boolean zB = invoiceEditView.b();
        if (zB != invoiceEditView.f70054r && (tVar = invoiceEditView.f70044e) != null) {
            String str = invoiceEditView.f70050n;
            int i16 = invoiceEditView.f70052p;
            invoiceEditView.f70054r = zB;
            ((AddInvoiceUI) tVar).K6();
        }
        boolean z16 = invoiceEditView.f70043d;
        if ((!z16 || invoiceEditView.f70054r) && z16 && invoiceEditView.f70054r) {
            invoiceEditView.f70047h.setTextColor(invoiceEditView.getResources().getColor(R.color.a0c));
        }
        invoiceEditView.d(invoiceEditView.f70047h.isFocused());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
